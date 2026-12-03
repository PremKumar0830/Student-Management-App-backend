const API_BASE_URL = 'http://localhost:8080/api';

// --- INITIALIZATION ---
document.addEventListener('DOMContentLoaded', () => {
    const currentPath = window.location.pathname;

    // Route Protection
    if (currentPath.includes('dashboard.html')) {
        const token = localStorage.getItem('jwt_token');
        if (!token) {
            window.location.href = 'index.html'; // Redirect to login if no token
        } else {
            // Set User Name in Header
            const userName = localStorage.getItem('user_name');
            if (userName && document.getElementById('userNameDisplay')) {
                document.getElementById('userNameDisplay').textContent = userName;
            }
            initDashboard();
        }
    } else {
        initLogin();
    }
});

// --- AUTHENTICATION MODULE ---
function initLogin() {
    const loginForm = document.getElementById('loginForm');

    if (loginForm) {
        loginForm.addEventListener('submit', async (e) => {
            e.preventDefault();

            const emailOrPhoneNo = document.getElementById('username').value;
            const passWord = document.getElementById('password').value; // Matches DTO exact spelling

            const btnText = document.getElementById('loginBtnText');
            const spinner = document.getElementById('loginSpinner');
            const errorMsg = document.getElementById('errorMessage');

            // UI Loading State
            btnText.textContent = 'Authenticating...';
            spinner.classList.remove('hidden');
            errorMsg.classList.add('hidden');

            try {
                const response = await fetch(`${API_BASE_URL}/login`, {
                    method: 'POST',
                    headers: { 'Content-Type': 'application/json' },
                    body: JSON.stringify({ emailOrPhoneNo, passWord })
                });

                if (!response.ok) {
                    throw new Error('Invalid credentials. Please try again.');
                }

                const data = await response.json();

                // Store JWT and Name
                localStorage.setItem('jwt_token', data.message); // Your StudentLoginResponseDto puts the token in "message"
                localStorage.setItem('user_name', data.name);

                // Redirect
                window.location.href = 'dashboard.html';

            } catch (error) {
                errorMsg.textContent = error.message;
                errorMsg.classList.remove('hidden');
            } finally {
                btnText.textContent = 'Sign In';
                spinner.classList.add('hidden');
            }
        });
    }
}

// --- SECURE API FETCH WRAPPER ---
async function fetchWithAuth(endpoint, options = {}) {
    const token = localStorage.getItem('jwt_token');

    const headers = {
        'Content-Type': 'application/json',
        'Authorization': `Bearer ${token}`,
        ...options.headers
    };

    const response = await fetch(`${API_BASE_URL}${endpoint}`, { ...options, headers });

    // Handle Token Expiry / Unauthorized
    if (response.status === 401 || response.status === 403) {
        localStorage.removeItem('jwt_token');
        localStorage.removeItem('user_name');
        window.location.href = 'index.html';
        throw new Error('Session expired. Please login again.');
    }

    return response;
}

// --- DASHBOARD MODULE ---
function initDashboard() {
    // Logout Handler
    document.getElementById('logoutBtn').addEventListener('click', () => {
        localStorage.removeItem('jwt_token');
        localStorage.removeItem('user_name');
        window.location.href = 'index.html';
    });

    // Create Student Form Handler
    const createForm = document.getElementById('createStudentForm');
    if (createForm) {
        createForm.addEventListener('submit', async (e) => {
            e.preventDefault();

            const payload = {
                firstName: document.getElementById('regFirstName').value,
                lastName: document.getElementById('regLastName').value,
                email: document.getElementById('regEmail').value,
                enrollmentId: document.getElementById('regEnrollmentId').value,
                phoneNo: document.getElementById('regPhone').value,
                password: document.getElementById('regPassword').value,
                department: document.getElementById('regDept').value,
                currentYear: parseInt(document.getElementById('regYear').value),
                dob: document.getElementById('regDob').value,
                emergencyContact: document.getElementById('regEmergency').value
            };

            const msgDiv = document.getElementById('registrationMessage');
            msgDiv.classList.remove('hidden', 'text-green-600', 'text-red-600');
            msgDiv.textContent = "Processing...";

            try {
                const response = await fetchWithAuth('/student/create', {
                    method: 'POST',
                    body: JSON.stringify(payload)
                });

                const result = await response.json();

                if (response.ok) {
                    msgDiv.textContent = `Success: ${result.message} (ID: ${result.enrollmentId})`;
                    msgDiv.classList.add('text-green-600');
                    createForm.reset();
                } else {
                    // Handle validation errors from GlobalExceptionHandler
                    const errorDetails = result.fieldErrors
                        ? Object.values(result.fieldErrors).join(', ')
                        : result.message;
                    msgDiv.textContent = `Error: ${errorDetails}`;
                    msgDiv.classList.add('text-red-600');
                }
            } catch (error) {
                msgDiv.textContent = error.message;
                msgDiv.classList.add('text-red-600');
            }
        });
    }

    // Load Courses Handler
    document.getElementById('loadCoursesBtn').addEventListener('click', async () => {
        const tbody = document.getElementById('courseTableBody');
        tbody.innerHTML = '<tr><td colspan="4" class="py-4 text-center text-slate-500">Loading...</td></tr>';

        try {
            // Using the paginated endpoint from CourseAndDepartmentController
            const response = await fetchWithAuth('/v1/courses?page=0&size=20');
            const data = await response.json();

            if (data.content && data.content.length > 0) {
                tbody.innerHTML = data.content.map(course => `
                    <tr class="hover:bg-slate-50">
                        <td class="py-3 px-6 border-b border-slate-100">${course.id}</td>
                        <td class="py-3 px-6 border-b border-slate-100 font-medium">${course.courseCode}</td>
                        <td class="py-3 px-6 border-b border-slate-100">${course.title}</td>
                        <td class="py-3 px-6 border-b border-slate-100">${course.department}</td>
                    </tr>
                `).join('');
            } else {
                tbody.innerHTML = '<tr><td colspan="4" class="py-4 text-center text-slate-500">No courses found in database</td></tr>';
            }
        } catch (error) {
            tbody.innerHTML = `<tr><td colspan="4" class="py-4 text-center text-red-500">Failed to load courses: ${error.message}</td></tr>`;
        }
    });
}