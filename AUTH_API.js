// AUTH_API.js
// Authentication API utilities for backend integration

const API_BASE_URL = '/api/auth'

/**
 * Login user with email and password
 * @param {string} email - User email
 * @param {string} password - User password
 * @returns {Promise<Object>} Authentication result
 */
export const loginUser = async (email, password) => {
  try {
    console.log('[AUTH_API] Attempting login for:', email)
    
    const response = await fetch(`${API_BASE_URL}/login`, {
      method: 'POST',
      headers: {
        'Content-Type': 'application/json',
      },
      credentials: 'include', // Include cookies for session management
      body: JSON.stringify({
        email: email.trim().toLowerCase(),
        password: password
      })
    })

    console.log('[AUTH_API] Login response status:', response.status)

    if (!response.ok) {
      if (response.status === 401) {
        throw new Error('Invalid email or password. Please check your credentials.')
      } else if (response.status === 403) {
        throw new Error('Account access denied. Please contact support.')
      } else if (response.status >= 500) {
        throw new Error('Server error. Please try again later.')
      } else {
        throw new Error(`Login failed with status: ${response.status}`)
      }
    }

    const data = await response.json()
    console.log('[AUTH_API] Login successful:', data)

    // Validate response structure
    if (!data.user) {
      throw new Error('Invalid response format from server')
    }

    // Normalize user role to lowercase for consistency
    if (data.user.role) {
      data.user.role = data.user.role.toLowerCase()
    }

    return {
      success: true,
      user: data.user,
      redirectPath: data.redirectPath || getDefaultRedirectPath(data.user.role),
      message: 'Login successful'
    }

  } catch (error) {
    console.error('[AUTH_API] Login error:', error)
    return {
      success: false,
      error: error.message || 'Authentication failed',
      user: null
    }
  }
}

/**
 * Register new user
 * @param {Object} userData - User registration data
 * @returns {Promise<Object>} Registration result
 */
export const registerUser = async (userData) => {
  try {
    console.log('[AUTH_API] Attempting registration for:', userData.email)
    
    // Prepare data according to backend RegisterRequest format
    const registrationRequest = {
      nationalId: userData.nationalId?.trim(),
      firstName: userData.firstName?.trim(),
      lastName: userData.lastName?.trim(),
      userName: userData.userName?.trim() || userData.email?.split('@')[0], // Auto-generate if not provided
      email: userData.email?.trim().toLowerCase(),
      phone: userData.phone?.trim(),
      password: userData.password,
      role: userData.role?.toUpperCase() || 'USER' // Backend expects uppercase
    }
    
    const response = await fetch(`${API_BASE_URL}/register`, {
      method: 'POST',
      headers: {
        'Content-Type': 'application/json',
      },
      credentials: 'include',
      body: JSON.stringify(registrationRequest)
    })

    console.log('[AUTH_API] Registration response status:', response.status)

    if (!response.ok) {
      if (response.status === 400) {
        const errorData = await response.json().catch(() => ({}))
        throw new Error(errorData.message || 'Invalid registration data. Please check all fields.')
      } else if (response.status === 409) {
        throw new Error('Email address is already registered. Please use a different email.')
      } else if (response.status === 422) {
        throw new Error('Some fields contain invalid data. Please check and try again.')
      } else if (response.status >= 500) {
        throw new Error('Server error. Please try again later.')
      } else {
        throw new Error(`Registration failed with status: ${response.status}`)
      }
    }

    const data = await response.json()
    console.log('[AUTH_API] Registration successful:', data)

    // Normalize user role to lowercase for frontend consistency
    if (data.role) {
      data.role = data.role.toLowerCase()
    }

    return {
      success: true,
      user: data,
      message: 'Registration successful'
    }

  } catch (error) {
    console.error('[AUTH_API] Registration error:', error)
    return {
      success: false,
      error: error.message || 'Registration failed',
      user: null
    }
  }
}

/**
 * Logout current user
 * @returns {Promise<Object>} Logout result
 */
export const logoutUser = async () => {
  try {
    console.log('[AUTH_API] Attempting logout')
    
    const response = await fetch(`${API_BASE_URL}/logout`, {
      method: 'POST',
      headers: {
        'Content-Type': 'application/json',
      },
      credentials: 'include'
    })

    console.log('[AUTH_API] Logout response status:', response.status)

    // Even if the backend request fails, we should clear frontend state
    return {
      success: true,
      message: 'Logged out successfully'
    }

  } catch (error) {
    console.error('[AUTH_API] Logout error:', error)
    // Still return success to clear frontend state
    return {
      success: true,
      message: 'Logged out (frontend only)',
      warning: 'Could not notify server of logout'
    }
  }
}

/**
 * Get default redirect path based on user role
 * @param {string} role - User role
 * @returns {string} Default redirect path
 */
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

/**
 * Validate email format
 * @param {string} email - Email to validate
 * @returns {boolean} Is valid email
 */
export const isValidEmail = (email) => {
  const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/
  return emailRegex.test(email)
}

/**
 * Validate password strength
 * @param {string} password - Password to validate
 * @returns {Object} Validation result
 */
export const validatePassword = (password) => {
  const errors = []
  
  if (password.length < 6) {
    errors.push('Password must be at least 6 characters long')
  }
  
  if (!/(?=.*[a-z])/.test(password)) {
    errors.push('Password must contain at least one lowercase letter')
  }
  
  if (!/(?=.*[A-Z])/.test(password)) {
    errors.push('Password must contain at least one uppercase letter')
  }
  
  if (!/(?=.*\d)/.test(password)) {
    errors.push('Password must contain at least one number')
  }

  return {
    isValid: errors.length === 0,
    errors: errors,
    strength: getPasswordStrength(password)
  }
}

/**
 * Get password strength level
 * @param {string} password - Password to check
 * @returns {string} Strength level
 */
const getPasswordStrength = (password) => {
  let score = 0
  
  if (password.length >= 6) score++
  if (password.length >= 10) score++
  if (/(?=.*[a-z])/.test(password)) score++
  if (/(?=.*[A-Z])/.test(password)) score++
  if (/(?=.*\d)/.test(password)) score++
  if (/(?=.*[@$!%*?&])/.test(password)) score++

  if (score <= 2) return 'weak'
  if (score <= 4) return 'medium'
  return 'strong'
}

// Export all functions
export default {
  loginUser,
  registerUser,
  logoutUser,
  getDefaultRedirectPath,
  isValidEmail,
  validatePassword
}
