# Wetzone Remodel API

Spring Boot API for the Vue 3 website.

Java source is organized by responsibility under `com.wetzoneremodel.remodel`: `api/controller`, `api/dto`, `service`, `exception`, and `config`. The application entry point stays in the root package so Spring component scanning includes these subpackages.

## Contact endpoint

`POST /api/contact` accepts the object already sent by the frontend:

```json
{
  "name": "王小明",
  "phone": "0912345678",
  "email": "customer@example.com",
  "service": "浴室翻修",
  "area": "台北市",
  "message": "想詢問浴室翻修的估價與施工時間。",
  "website": ""
}
```

On success the API returns HTTP 200 with `{"success":true,"message":"聯絡需求已送出。"}`. Invalid form data returns HTTP 400. A Resend failure returns HTTP 502. The hidden `website` honeypot field is silently accepted without sending an email.

## Resend configuration

The example values are in `src/main/resources/application.properties`. Set these environment variables before starting the backend:

```powershell
$env:RESEND_API_KEY = "re_your_resend_api_key"
$env:RESEND_FROM_EMAIL = "Wetzone Remodel <contact@your-verified-domain.com>"
$env:RESEND_TO_EMAIL = "your-inbox@example.com"
$env:FRONTEND_ORIGINS = "http://localhost:5173"
.\mvnw.cmd spring-boot:run
```

`RESEND_FROM_EMAIL` must use a sender domain configured in Resend. The visitor's email is used as `reply_to` when supplied. The Resend API key stays on the backend and must not be added to the Vue app or its `VITE_` variables.
