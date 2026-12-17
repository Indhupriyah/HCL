# Day 25 - RESTful API Development

## Topics Covered

- Controllers and request mapping
- Request and response DTOs
- Path variables
- Query parameters
- Content negotiation

## What I Learned

A REST controller receives HTTP requests and returns data to the client. In Spring Boot, `@RestController` combines controller behavior with response-body serialization.

### Request Mapping

- `@RequestMapping` defines a common URL prefix.
- `@GetMapping` handles GET requests.
- `@PostMapping` handles POST requests.
- `@PutMapping` handles PUT requests.
- `@PatchMapping` handles PATCH requests.
- `@DeleteMapping` handles DELETE requests.

### Path Variables and Query Parameters

A path variable identifies a particular resource, for example `/api/students/5`. A query parameter filters or changes the result, for example `/api/students?department=CSE`.

### DTOs

A request DTO defines the fields accepted from a client. A response DTO defines the fields returned by the API. DTOs prevent the API from exposing persistence entities directly.

### Content Negotiation

The `Accept` request header tells the server which response media types the client can accept. The `Content-Type` header identifies the format of the request body. Spring MVC can use these headers to select and serialize representations.

## Practical File

- `StudentRestController.java` demonstrates request mappings, a path variable, a query parameter, and DTO-based responses.

## Example Requests

```http
GET /api/students/5
GET /api/students?department=CSE
Accept: application/json
```

## Conclusion

I learned how Spring controllers map HTTP requests to Java methods and how DTOs, URL parameters and content negotiation help build clean REST APIs.
