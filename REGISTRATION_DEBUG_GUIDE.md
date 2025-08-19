# 🐛 **Registration Debug Guide**

## **Quick Test to Debug Registration Issue**

### **1. Check if Backend is Running:**
```bash
# Make sure your Spring Boot app is running on port 5050
curl http://localhost:5050/api/auth/register -X POST -H "Content-Type: application/json" -d '{"firstName":"Test","lastName":"User","email":"test@example.com","password":"password123","userName":"testuser","phone":"123456789","nationalId":"1234567890","role":"USER"}'
```

### **2. Check Browser Console:**
Open browser DevTools (F12) → Console tab and look for error messages when registration fails.

### **3. Check Network Tab:**
Open DevTools → Network tab → Try registration → Look at the `/api/auth/register` request:
- **Status Code**: Should be 200 for success
- **Response**: Check what error message is returned

### **4. Common Issues & Solutions:**

#### **Issue 1: CORS Error**
**Symptoms**: Console shows CORS policy error
**Solution**: Restart your Spring Boot application to reload WebConfig

#### **Issue 2: 404 Not Found**
**Symptoms**: Network tab shows 404 for `/api/auth/register`
**Solution**: Check if backend is running on correct port (5050)

#### **Issue 3: 400 Bad Request**
**Symptoms**: Status 400 with validation error
**Solution**: Check if all required fields are filled

#### **Issue 4: Database Error**
**Symptoms**: 500 Internal Server Error
**Solution**: Check database connection and table structure

#### **Issue 5: Email Already Exists**
**Symptoms**: Error message about duplicate email
**Solution**: Use a different email address

### **5. Manual Test Data:**
```javascript
// Use this test data in your registration form:
{
  firstName: "John",
  lastName: "Doe", 
  userName: "johndoe",
  email: "john.doe.test@example.com", // Use unique email
  phone: "+255123456789",
  nationalId: "19950101001122",
  password: "password123",
  confirmPassword: "password123"
}
```

### **6. Backend Logs:**
Check your Spring Boot console for error messages when registration fails.

### **7. Test with cURL:**
```bash
# Test registration directly with backend
curl -X POST http://localhost:5050/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "Test",
    "lastName": "User",
    "userName": "testuser",
    "email": "test123@example.com",
    "phone": "123456789",
    "nationalId": "1234567890",
    "password": "password123",
    "role": "USER"
  }'
```

### **8. Updated Error Handling:**
The API now provides better error messages:
- ✅ Email already exists detection
- ✅ Detailed console logging  
- ✅ Better error responses
- ✅ Input validation

---

## **Try Registration Again:**

1. **Restart your Spring Boot backend**
2. **Use a unique email address**
3. **Fill all required fields**
4. **Check browser console for detailed error messages**

The registration should now work with improved error handling! Let me know what error message you see in the console.
