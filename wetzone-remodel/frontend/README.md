# Wetzone Remodel Frontend

Vue 3 + Vite frontend for the renovation services site. It is configured for a separate frontend deployment and a Spring Boot API.

## Local development

```powershell
npm install
npm run dev
```

Open <http://localhost:5173>. Vite serves selected images from `public/image` and proxies `/api` requests to `http://localhost:8080`.

## Production build

First deploy the Spring Boot API and copy its public URL into `.env.production`:

```powershell
Copy-Item .env.example .env.production
# Edit .env.production and set VITE_API_BASE_URL=https://YOUR-BACKEND-URL
npm run build
```

The build output is `dist/`. Deploy it as a separate Cloud Run Static runtime service:

```powershell
gcloud beta run deploy wetzone-frontend --source ./dist --no-build --base-image=static24 --region asia-east1 --allow-unauthenticated
```

Set the backend Cloud Run service's `FRONTEND_ORIGINS` environment variable to the frontend service's exact origin (the exact Cloud Run frontend service URL shown after deployment, without a trailing slash). The backend CORS configuration reads that value for `/api/**`.

The form calls `POST ${VITE_API_BASE_URL}/api/contact` (or `/api/contact` in local development). Configure `RESEND_API_KEY`, `RESEND_FROM_EMAIL`, and `RESEND_TO_EMAIL` on the Spring Boot service before form submissions can send email. See `../backend/README.md` for the request format and local setup.
