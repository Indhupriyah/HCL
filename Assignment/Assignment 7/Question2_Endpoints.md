# Question 2 - Public and Protected Endpoints

## Endpoint Configuration

| Endpoint | Access rule | Expected result |
|---|---|---|
| GET /api/public | Public; no login required | 200 |
| POST /api/auth/login | Public; credentials required | 200 for valid credentials |
| GET /api/student/profile | STUDENT or ADMIN | 401 without token; 200 with allowed role |
| GET /api/admin/dashboard | ADMIN only | 401 without token; 403 for STUDENT; 200 for ADMIN |

The actual access rules are configured in `SecurityConfig.java`.

## Test Commands

Public endpoint:

```bash
curl -i http://localhost:8080/api/public
```

Protected endpoint without a token:

```bash
curl -i http://localhost:8080/api/student/profile
```

Login:

```bash
curl -i -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"student","password":"student123"}'
```

Use the returned token:

```bash
curl -i http://localhost:8080/api/student/profile \
  -H "Authorization: Bearer STUDENT_ACCESS_TOKEN"
```

Try the admin endpoint with the student token. It should return 403:

```bash
curl -i http://localhost:8080/api/admin/dashboard \
  -H "Authorization: Bearer STUDENT_ACCESS_TOKEN"
```

Login as admin and repeat the request with the admin token. It should return 200.

## Test Evidence

Run these requests in Postman or curl and attach screenshots or saved response output to the submission. The status codes above are expected outcomes; they are not claimed as tests already executed.
