document.getElementById('studentLoginForm')?.addEventListener('submit', async (e) => {
    e.preventDefault();
    const email = document.getElementById('studentEmail').value;
    const password = document.getElementById('studentPassword').value;

    try {
        const response = await fetch(`/api/auth/student/login?email=${email}&password=${password}`, {
            method: 'POST'
        });

        if (response.ok) {
            const student = await response.json();
            localStorage.setItem('student', JSON.stringify(student));
            window.location.href = '/student-dashboard.html';
        } else {
            document.getElementById('loginMsg').innerText = "Invalid Student Credentials";
        }
    } catch (err) {
        console.error(err);
    }
});

document.getElementById('adminLoginForm')?.addEventListener('submit', async (e) => {
    e.preventDefault();
    const username = document.getElementById('adminUsername').value;
    const password = document.getElementById('adminPassword').value;

    try {
        const response = await fetch(`/api/auth/admin/login?username=${username}&password=${password}`, {
            method: 'POST'
        });

        if (response.ok) {
            const admin = await response.json();
            localStorage.setItem('admin', JSON.stringify(admin));
            window.location.href = '/admin-dashboard.html';
        } else {
            document.getElementById('loginMsg').innerText = "Invalid Admin Credentials";
        }
    } catch (err) {
        console.error(err);
    }
});
