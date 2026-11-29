const express = require('express');
const Eureka = require('eureka-js-client').Eureka;
const app = express();
const port = process.env.PORT || 8083; // Port par défaut 8083

app.get('/api/meetings/hello', (req, res) => {
    res.send('Hello from Meeting Service!');
});

app.get('/api/meetings/health', (req, res) => {
    res.status(200).send('OK');
});

// Configuration du client Eureka
const client = new Eureka({
    instance: {
        app: 'MEETING', // Nom dans Eureka
        hostName: 'localhost',
        ipAddr: '127.0.0.1',
        statusPageUrl: `http://localhost:${port}/api/meetings/health`,
        healthCheckUrl: `http://localhost:${port}/api/meetings/health`,
        port: {
            '$': port,
            '@enabled': 'true',
        },
        vipAddress: 'MEETING',
        dataCenterInfo: {
            '@class': 'com.netflix.appinfo.InstanceInfo$DefaultDataCenterInfo',
            name: 'MyOwn',
        },
    },
    eureka: {
        host: 'localhost',
        port: 8761,
        servicePath: '/eureka/apps/',
    },
});

// Route pour le Bonus : Appeler Candidat via Eureka
app.get('/api/meetings/call-candidat/:id', async (req, res) => {
    try {
        const id = req.params.id;
        
        // 1. Demander l'adresse de CANDIDAT à Eureka
        const instances = client.getInstancesByAppId('CANDIDAT');
        
        if (!instances || instances.length === 0) {
            return res.status(404).send("Candidat service introuvable sur Eureka");
        }

        // 2. Construire l'URL dynamiquement
        const candidatInstance = instances[0];
        const candidatUrl = `http://${candidatInstance.hostName}:${candidatInstance.port.$}/api/candidates/${id}`;
        
        console.log("Appel vers l'URL découverte :", candidatUrl);

        // 3. Faire l'appel HTTP (Node 18+ a fetch intégré)
        const response = await fetch(candidatUrl);
        const data = await response.text();
        
        // 4. Renvoyer la réponse
        res.send(`Réponse de Candidat via Eureka : ${data}`);

    } catch (error) {
        console.error(error);
        res.status(500).send("Erreur lors de l'appel à Candidat");
    }
});

// Démarrer le serveur Express
app.listen(port, () => {
    console.log(`Meeting Service running on port ${port}`);
    // Démarrer l'enregistrement Eureka
    client.start((error) => {
        console.log(error || 'Eureka client started for MEETING');
    });
});

// Gérer l'arrêt proprement
process.on('SIGINT', () => {
    client.stop(() => {
        console.log('Eureka client stopped');
        process.exit();
    });
});