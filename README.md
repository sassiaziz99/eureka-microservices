# TP : Service Discovery avec Eureka

## Membres de l'équipe
- [Votre Nom]
- [Nom du coéquipier]

## Architecture
Ce projet met en place une architecture microservices avec un serveur de découverte (Eureka).
- **Eureka Server** : Java (Port 8761)
- **Candidat** : Java (Port 8081)
- **Job** : Java (Port 8082)
- **Meeting** : Node.js (Port 8083)
- **Notification** : Python (Port 8084)

## Preuve de fonctionnement
![Dashboard Eureka](lien_vers_votre_image.png)
*(Ici, insérez la capture d'écran de votre dashboard Eureka avec les 4 services en UP)*

## Comment lancer le projet
1. Lancer `eureka-server`.
2. Lancer les microservices `candidat` et `job`.
3. Lancer `meeting-service` (npm install && node server.js).
4. Lancer `notification-service` (pip install -r requirements.txt && python main.py).

## Bonus réalisé
Appel inter-services via Eureka : `GET http://localhost:8083/api/meetings/call-candidat/42`

<img width="1901" height="867" alt="image" src="https://github.com/user-attachments/assets/239b89c1-3043-47df-956e-a019d3f63867" />
<img width="1901" height="716" alt="image" src="https://github.com/user-attachments/assets/6cf63f43-b8b3-4498-b75a-79b50ad35afe" />
