# UrbanThread — Clothing Store (Spring Boot + Thymeleaf)

A full e-commerce demo app: product catalog, cart, login/signup, checkout.
Built to plug into the same Jenkins → Docker → Kubernetes → HAProxy → Prometheus/Grafana
pipeline you already have running.

## Features
- Product listing with category filters (Men, Women, Kids, Accessories)
- Product detail pages
- Signup / Login (Spring Security, BCrypt-hashed passwords)
- Cart (add/update/remove, persisted per user in H2 database)
- Checkout with shipping address → order confirmation
- `/actuator/health` and `/actuator/prometheus` endpoints (same as before, for your existing monitoring)

## Tech
- Spring Boot 3, Java 17
- Thymeleaf (server-rendered HTML — no separate frontend build step)
- Spring Security
- Spring Data JPA + H2 (file-based, so data survives pod restarts as long as the pod itself isn't deleted)
- Plain CSS (no frontend framework/build tools needed)

## Run locally first (recommended before dockerizing)

```bash
mvn clean package
java -jar target/clothing-store.jar
```

Open: `http://localhost:8080`

You should see the home page with 14 seeded products. Try:
1. Sign up for an account
2. Log in
3. Add a product to cart
4. Go to cart → checkout → place order

## Deploy through your existing pipeline

1. Push this folder to a **new** GitHub repo, e.g. `clothing-store`
2. Update `Jenkinsfile` — confirm `IMAGE_NAME` and the GitHub URL match your repo
3. Create a new Jenkins pipeline job pointing at this repo (same steps as before —
   Manage Jenkins → credentials `dockerhub-creds` should already exist from your last project)
4. Apply the Kubernetes manifests once, so the Deployment/Service exist for Jenkins to update:
   ```bash
   kubectl apply -f k8s/deployment.yaml
   kubectl apply -f k8s/service.yaml
   kubectl apply -f k8s/hpa.yaml
   ```
5. Run the Jenkins job (Build Now) — it will build, dockerize, push, and deploy

## Access it

```bash
minikube service clothing-store-service --url
```

Note: this app uses **NodePort 30090** (not 30080, which your old sample app used) so both
can run side by side without conflicting.

## Notes on the database
- H2 is file-based at `/tmp/storedb` inside the container. This is fine for a demo/practice
  project, but since `/tmp` isn't a persistent volume, **data resets if the pod is deleted
  and recreated** (not on simple restarts of the same pod). For real persistence, mount a
  PersistentVolumeClaim at `/tmp` or switch to PostgreSQL/MySQL — ask if you want that added.
- Debug console: `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:file:/tmp/storedb`,
  user: `sa`, no password) — useful to inspect tables while developing.

## Default seeded data
14 products across 4 categories are auto-created on first run via `DataSeeder.java`.
No products are duplicated on restart (it only seeds if the table is empty).
