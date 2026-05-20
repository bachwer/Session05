# Product API - Short Documentation

Checklist (what I created for you):
- [x] Postman collection: `ProductAPI_JPA.postman_collection.json` (Postman v2.1)
- [x] Collection variables: `baseUrl` (default `http://localhost:8080`) and `productId` (empty)
- [x] Requests with tests in logical order: create -> validation error -> list -> get by id (success/fail) -> put -> patch -> delete
- [x] Tests save created `productId` into collection variable for subsequent requests

---

Base URL

- Default collection variable `{{baseUrl}}` is set to: `http://localhost:8080`. Change this value in Postman if your server runs on a different host/port.

Endpoints (summary)

- GET /products
  - Description: Return list of products
  - Success status: 200
  - Response (example):
    ```json
    [
      { "id": 1, "name": "Product A", "price": 9.9, "description": "..." }
    ]
    ```

- GET /products/{id}
  - Description: Return a single product by id
  - Success status: 200 (response contains `id`)
  - Not found: 404

- POST /products
  - Description: Create a new product
  - Success status: 200 or 201 (test accepts either)
  - Request body (JSON example):
    ```json
    {
      "name": "Example product",
      "price": 19.99,
      "description": "A sample product created by Postman collection"
    }
    ```
  - Validation error: expected 400 (example: missing `name` or invalid `price`)

- PUT /products/{id}
  - Description: Replace entire product
  - Success status: 200
  - Request body example: same as POST

- PATCH /products/{id}
  - Description: Partial update
  - Success status: 200
  - Request body example:
    ```json
    { "price": 24.99 }
    ```

- DELETE /products/{id}
  - Description: Delete product
  - Success status: 200 or 204

Postman collection: tests and automation

- File created: `ProductAPI_JPA.postman_collection.json` (located at project root). Import it into Postman:
  1. Open Postman → File → Import → select the JSON file
  2. The collection will appear in the Collections sidebar

- Collection variables:
  - `baseUrl` — change to your running server host:port (e.g., `http://localhost:8080`)
  - `productId` — initially empty; will be set automatically by the successful POST test

Tests implemented (per request)

- POST (create success):
  - Accepts status 200 or 201
  - Asserts response JSON contains property `id`
  - Saves `id` to collection variable `productId` with `pm.collectionVariables.set('productId', id)`

- POST (validation error):
  - Expects 400

- GET (list):
  - Expects 200
  - Asserts response is an array

- GET (by id success):
  - Expects 200
  - Asserts response contains `id`

- GET (by id not found):
  - Expects 404

- PUT / PATCH:
  - Expects 200
  - Asserts response contains `id`

- DELETE:
  - Accepts 200 or 204

Running the full collection with Postman Runner

1. Start your Spring Boot server locally (example):

```bash
./gradlew bootRun
```

2. Open Postman → Collections → select `ProductAPI_JPA` → Run
3. In Runner, make sure collection variable `baseUrl` points to the running server (Runner will use the collection-level variable)
4. Click `Run` to execute all requests in order. The collection is already ordered so it will:
   - Create a new product (POST success) and save its id
   - Attempt a POST validation error
   - List products
   - GET the created product by id
   - GET a non-existent product (should return 404)
   - PUT the created product
   - PATCH the created product
   - DELETE the created product

5. After the run completes, take a screenshot of the Runner results showing green (passed) or red (failed) tests and attach it to your submission.

Notes and troubleshooting

- Status code differences: some implementations return 200 instead of 201 for create, or 200 instead of 204 for delete. The collection is written to accept common variants for create (200/201) and delete (200/204). If your API uses different codes, edit the Tests script in Postman to change the expected status code(s).

- If the POST test fails to save `productId` (e.g., your API uses a different property name or nested response), open the POST response in Postman and update the Tests script to set `productId` correctly, for example:

```js
var json = pm.response.json();
pm.collectionVariables.set('productId', json.data.id.toString());
```

- If your API requires authentication, add required Authorization (Bearer token) to the collection or set a pre-request script.

Files submitted

- ProductAPI_JPA.postman_collection.json  (Postman collection with tests)
- API_DOC.md (this file)

If you want, I can also:
- Adjust expected status codes to match your API exactly (tell me which codes are used),
- Add authentication headers/pre-request scripts,
- Add more validation checks on response payloads (field types/values), or
- Create an exported Runner report (if you can provide a screenshot after running).

