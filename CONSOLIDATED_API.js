// CONSOLIDATED_API.js - Single API file for all endpoints
// This replaces all the separate API files

const API_BASE_URL = 'http://localhost:5050/api' // Use full URL to avoid CORS issues

/**
 * Generic API request function
 */
const apiRequest = async (endpoint, options = {}) => {
  try {
    console.log(`[API] Making request to: ${API_BASE_URL}${endpoint}`, { 
      method: options.method || 'GET',
      headers: options.headers 
    })
    
    const response = await fetch(`${API_BASE_URL}${endpoint}`, {
      headers: {
        'Content-Type': 'application/json',
        ...options.headers
      },
      credentials: 'include', // Include cookies
      ...options
    })

    console.log(`[API] Response status for ${endpoint}:`, response.status)

    if (!response.ok) {
      let errorText
      try {
        errorText = await response.text()
        console.error(`[API] Error response for ${endpoint}:`, errorText)
      } catch (e) {
        errorText = `HTTP ${response.status}`
      }
      throw new Error(`API Error ${response.status}: ${errorText}`)
    }

    const data = await response.json()
    console.log(`[API] Success response for ${endpoint}:`, data)
    return data
    
  } catch (error) {
    console.error(`[API] Request failed for ${endpoint}:`, error)
    throw error
  }
}

// ================================
// AUTHENTICATION APIs
// ================================

export const loginUser = async (email, password) => {
  const data = await apiRequest('/auth/login', {
    method: 'POST',
    body: JSON.stringify({ email, password })
  })
  
  // Normalize role to lowercase
  if (data.user?.role) {
    data.user.role = data.user.role.toLowerCase()
  }
  
  return { success: true, user: data.user, redirectPath: data.redirectPath }
}

export const registerUser = async (userData) => {
  try {
    console.log('[API] Attempting registration with data:', { ...userData, password: '[HIDDEN]' })
    
    const registrationRequest = {
      nationalId: userData.nationalId?.trim(),
      firstName: userData.firstName?.trim(),
      lastName: userData.lastName?.trim(),
      userName: userData.userName?.trim() || userData.email?.split('@')[0],
      email: userData.email?.trim().toLowerCase(),
      phone: userData.phone?.trim(),
      password: userData.password,
      role: userData.role?.toUpperCase() || 'USER' // 🔒 Accept role from userData
    }
    
    console.log('[API] Sending registration request:', { ...registrationRequest, password: '[HIDDEN]' })
    
    const data = await apiRequest('/auth/register', {
      method: 'POST',
      body: JSON.stringify(registrationRequest)
    })
    
    console.log('[API] Registration successful:', data)
    return { success: true, user: data }
    
  } catch (error) {
    console.error('[API] Registration failed:', error)
    
    let errorMessage = 'Registration failed'
    
    if (error.message.includes('400')) {
      errorMessage = 'Invalid registration data. Please check all fields.'
    } else if (error.message.includes('Email already exists')) {
      errorMessage = 'This email is already registered. Please use a different email.'
    } else if (error.message.includes('409')) {
      errorMessage = 'Email address is already registered'
    } else if (error.message.includes('500')) {
      errorMessage = 'Server error. Please try again later.'
    } else {
      errorMessage = error.message || 'Registration failed'
    }
    
    return { 
      success: false, 
      error: errorMessage,
      user: null 
    }
  }
}

export const logoutUser = async () => {
  try {
    await apiRequest('/auth/logout', { method: 'POST' })
  } catch (error) {
    console.warn('Logout failed:', error)
  }
  return { success: true }
}

// ================================
// APPLICATION APIs
// ================================

export const submitApplication = async (formData, userEmail) => {
  console.log('🚀 Submitting application with data:', formData)
  
  // Transform frontend data to backend format
  const applicationData = {
    transferType: formData.transferType,
    submittedBy: userEmail,
    userName: formData.userName,
    userPhone: formData.userPhone,
    userAddress: formData.userAddress,
    userEmail: formData.userEmail,
    currentOwner: formData.currentOwner || null,
    newOwner: formData.newOwner,
    vehicleType: formData.vehicleType,
    vehicleMake: formData.vehicleMake,
    vehicleModel: formData.vehicleModel,
    vehicleColor: formData.vehicleColor,
    vehiclePlateNumber: formData.vehiclePlateNumber,
    description: formData.description || '',
    paymentMethod: formData.paymentMethod,
    paymentAmount: parseFloat(formData.paymentAmount),
    paymentReference: formData.paymentReference,
    paymentStatus: 'pending',
    status: 'pending',
    courtOrderId: formData.courtOrderId
  }

  console.log('📤 Sending to backend:', applicationData)

  // Use the correct endpoint from ApplicationController
  const data = await apiRequest('/applications', {
    method: 'POST',
    body: JSON.stringify(applicationData)
  })

  console.log('✅ Application submitted successfully:', data)
  return { success: true, data }
}

// ================================
// USER APIs
// ================================

export const getUserApplications = async (email) => {
  const data = await apiRequest(`/users/${email}/applications`)
  return { data }
}

export const getUserProfile = async (email) => {
  const data = await apiRequest(`/users/${email}/profile`)
  return { data }
}

export const updateUserProfile = async (email, userData) => {
  const data = await apiRequest(`/users/${email}/profile`, {
    method: 'PUT',
    body: JSON.stringify(userData)
  })
  return { data }
}

// ================================
// STAFF APIs
// ================================

export const getStaffApplications = async () => {
  const data = await apiRequest('/staff/applications')
  return { data }
}

export const getPendingApplications = async () => {
  const data = await apiRequest('/staff/applications/pending')
  return { data }
}

export const updateApplicationStatus = async (applicationId, status, comments = '') => {
  let endpoint
  let body = null

  switch (status.toLowerCase()) {
    case 'approved':
      endpoint = `/staff/applications/${applicationId}/approve`
      break
    case 'rejected':
      endpoint = `/staff/applications/${applicationId}/reject`
      break
    case 'under_review':
      endpoint = `/staff/applications/${applicationId}/under-review`
      break
    default:
      endpoint = `/staff/applications/${applicationId}/review`
      body = JSON.stringify({ status: status.toUpperCase(), comments })
  }

  const data = await apiRequest(endpoint, {
    method: 'PUT',
    body
  })
  return { data }
}

// ================================
// ADMIN APIs
// ================================

export const getAllUsers = async () => {
  const data = await apiRequest('/admin/users')
  return { data }
}

export const getAllApplicationsAdmin = async () => {
  const data = await apiRequest('/admin/applications')
  return { data }
}

export const createStaffUser = async (userData) => {
  const data = await apiRequest('/admin/staff/create', {
    method: 'POST',
    body: JSON.stringify(userData)
  })
  return { data }
}

export const deleteUser = async (userId) => {
  const data = await apiRequest(`/admin/users/${userId}`, {
    method: 'DELETE'
  })
  return { data }
}

export const getAdminStats = async () => {
  const data = await apiRequest('/admin/stats')
  return { data }
}

// ================================
// UTILITY FUNCTIONS
// ================================

export const isValidEmail = (email) => {
  const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/
  return emailRegex.test(email)
}

export const getDefaultRedirectPath = (role) => {
  switch (role?.toLowerCase()) {
    case 'admin':
      return '/admin-dashboard'
    case 'staff':
      return '/staff-dashboard'
    case 'user':
    default:
      return '/user-dashboard'
  }
}

// Export everything as default for easy importing
export default {
  // Auth
  loginUser,
  registerUser,
  logoutUser,
  
  // Applications
  submitApplication,
  
  // User
  getUserApplications,
  getUserProfile,
  updateUserProfile,
  
  // Staff
  getStaffApplications,
  getPendingApplications,
  updateApplicationStatus,
  
  // Admin
  getAllUsers,
  getAllApplicationsAdmin,
  createStaffUser,
  deleteUser,
  getAdminStats,
  
  // Utils
  isValidEmail,
  getDefaultRedirectPath
}
