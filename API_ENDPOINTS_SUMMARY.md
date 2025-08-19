# API Endpoints Summary

## ApplicationController (/api/applications)

### GET Endpoints:
- `GET /api/applications` - Get all applications
- `GET /api/applications/user/{userId}` - Get applications for specific user
- `GET /api/applications/{id}` - Get specific application by ID
- `GET /api/applications/status/{status}` - Get applications by status

### POST Endpoints:
- `POST /api/applications` - Submit new application (JSON)
- `POST /api/applications/user/{email}` - Submit application for specific user (JSON)

### PATCH Endpoints:
- `PATCH /api/applications/{id}/status` - Update application status (JSON)

### Other Endpoints:
- `POST /api/applications/{id}/documents` - Upload document (multipart)

## UserController (/api/users)
- `GET /api/users/{email}/applications` - Get user applications
- `POST /api/users/{email}/applications` - Submit application for user

## StaffController (/api/staff)
- `GET /api/staff/applications` - Get all applications (staff view)
- `GET /api/staff/applications/pending` - Get pending applications
- `GET /api/staff/applications/{id}` - Get specific application

## AdminController (/api/admin)
- `GET /api/admin/applications` - Get all applications (admin view)

## Common Issues:
1. **Method Not Supported**: Check if frontend is using correct HTTP method
2. **Wrong Endpoint**: Verify the URL path matches exactly
3. **Missing Content-Type**: Ensure JSON requests include "Content-Type: application/json"
4. **CORS Issues**: Check if frontend origin is in allowed list

## Debug Commands:
```bash
# Test GET all applications
curl -X GET "http://localhost:5050/api/applications"

# Test GET user applications
curl -X GET "http://localhost:5050/api/applications/user/test@example.com"

# Test POST new application
curl -X POST "http://localhost:5050/api/applications" \
  -H "Content-Type: application/json" \
  -d '{"userName":"Test User","userEmail":"test@example.com",...}'
```
