## Step 1: Install Keycloak in Docker Container
``` 
docker-compose up -d 
```
or
```
docker run -d \
  --name keycloak \
  -p 9080:8080 \
  -e KEYCLOAK_ADMIN=admin \
  -e KEYCLOAK_ADMIN_PASSWORD=admin \
  -v keycloak-data:/opt/keycloak/data \
  quay.io/keycloak/keycloak:23.0 \
  start-dev
```


## Step 2: Configure Keycloak

Login to Keycloak Admin Console

URL: http://localhost:9080
Username: admin
Password: admin

- Create a Realm

Click on the dropdown at top left (says "Keycloak" or "master")
Click "Create Realm"
Name: demo-realm
Click "Create"


- Create a Client

Go to "Clients" in the left menu
Click "Create client"
General Settings:

Client ID: spring-client
Client authentication: ON (toggle it)
Click "Next"


Capability config:

Standard flow: OFF
Direct access grants: OFF
Service accounts roles: ON (this enables client credentials flow)
Click "Next"


Click "Save"


- Get Client Credentials

Go to the "Credentials" tab of your client
Copy the "Client secret" - you'll need this


- Create a Client Role (Optional but recommended)

Go to "Clients" → "spring-client" → "Roles" tab
Click "Create role"
Role name: app-access
Click "Save"


- Assign Role to Service Account

Go to "Clients" → "spring-client" → "Service account roles" tab
Click "Assign role"
Filter by clients and select the app-access role
Click "Assign"

### Start the Application Server
Copy the client secret to application.yaml
Then start the server

```declarative
mvn spring-boot:run
```
## Step 3:  Testing the OAuth Flow
1. Get an access token from Keycloak:
   ```
   curl -X POST http://localhost:9080/realms/demo-realm/protocol/openid-connect/token \
   -H "Content-Type: application/x-www-form-urlencoded" \
   -d "client_id=spring-client" \
   -d "client_secret=YOUR_CLIENT_SECRET_HERE" \
   -d "grant_type=client_credentials"
   ```
   This will return a JSON response with an access_token.

3. Test the endpoints
   
- Public endpoint (no token needed):
   ```
    curl http://localhost:8081/api/public/hello
   ```

- Secured endpoint (requires token):
 
   ```
   curl -H "Authorization: Bearer YOUR_ACCESS_TOKEN" \
   http://localhost:8081/api/secured/hello
   ```
- Secured endpoint (requires token):

   ```
   curl -H "Authorization: Bearer YOUR_ACCESS_TOKEN" \
  http://localhost:8081/api/admin/data
   ```


## The Workflow
Here's what happens step-by-step:
```
┌──────────────┐                                    ┌──────────────┐
│              │  1. Request Token                  │              │
│   Client     │───────────────────────────────────>│  Keycloak    │
│ Application  │    (client_id + client_secret)     │ (Auth Server)│
│              │                                     │              │
│              │  2. Return Access Token            │              │
│              │<───────────────────────────────────│              │
└──────────────┘                                    └──────────────┘
│                                                     
│ 3. Call API with Token                             
│    (Bearer token in header)                        
▼                                                     
┌──────────────┐                                            
│              │  4. Validate Token                         
│   Spring     │     - Check signature                      
│    Boot      │     - Check expiration                     
│  (Resource   │     - Extract roles                        
│   Server)    │                                            
│              │  5. Return Protected Data                  
└──────────────┘
```


### Detailed Steps:

Client requests a token: A client application (could be another microservice, a script, a background job) sends its client_id and client_secret to Keycloak
Keycloak validates and issues token: Keycloak checks the credentials and returns a JWT (JSON Web Token) containing:

Expiration time
Client ID
Roles/permissions
Other claims


Client calls the API: The client includes this token in the Authorization header when calling your Spring Boot API
Spring Boot validates the token:

Verifies the token signature using Keycloak's public keys
Checks if it's expired
Extracts the roles/permissions


Spring Boot returns the response: If everything is valid, it processes the request and returns data
