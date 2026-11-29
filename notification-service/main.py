from fastapi import FastAPI
from contextlib import asynccontextmanager
import py_eureka_client.eureka_client as eureka_client
import uvicorn
import os

# On définit la fonction lifespan pour gérer le démarrage et l'arrêt
@asynccontextmanager
async def lifespan(app: FastAPI):
    # Code exécuté au DÉMARRAGE
    port = int(os.environ.get("PORT", 8084))
    
    # Utilisation de init_async avec await
    await eureka_client.init_async(
        eureka_server="http://localhost:8761/eureka",
        app_name="NOTIFICATION",
        instance_port=port,
        instance_host="localhost",
        status_page_url=f"http://localhost:{port}/api/notifications/health",
        health_check_url=f"http://localhost:{port}/api/notifications/health"
    )
    print("Eureka client started for NOTIFICATION")
    
    yield  # L'application tourne ici
    
    # Code exécuté à l'ARRÊT
    await eureka_client.stop_async()
    print("Eureka client stopped")

# On passe la fonction lifespan à l'application FastAPI
app = FastAPI(lifespan=lifespan)

@app.get("/api/notifications/hello")
def read_root():
    return {"message": "Hello from Notification Service!"}

@app.get("/api/notifications/health")
def health_check():
    return {"status": "OK"}

if __name__ == "__main__":
    # On récupère le port ici aussi pour Uvicorn
    port = int(os.environ.get("PORT", 8084))
    uvicorn.run(app, host="0.0.0.0", port=port)