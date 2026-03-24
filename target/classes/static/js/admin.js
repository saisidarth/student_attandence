async function loadDashboard() {
    const admin = JSON.parse(localStorage.getItem('admin'));
    if (!admin) window.location.href = '/index.html';

    if (admin.name) document.getElementById('adminName').innerText = admin.name;

    // Load Students
    const resStud = await fetch('/api/admin/students');
    const students = await resStud.json();
    document.getElementById('totalStudents').innerText = students.length;

    const studTbody = document.querySelector('#studentsTable tbody');
    studTbody.innerHTML = students.map(s => `
        <tr class="animate-fade">
            <td><span class="fw-bold">${s.studentId}</span></td>
            <td>${s.name}</td>
            <td>${s.email}</td>
            <td><span class="badge rounded-pill bg-success-subtle text-success px-3 border border-success">Verified</span></td>
        </tr>
    `).join('');

    // Load Classes
    const resClass = await fetch('/api/admin/classes');
    const classes = await resClass.json();
    document.getElementById('totalClasses').innerText = classes.length;

    const classSelect = document.getElementById('classSelect');
    classSelect.innerHTML = classes.map(c => `<option value="${c.id}">${c.className} (${c.teacherName})</option>`).join('');
}

async function generateQR() {
    const classId = document.getElementById('classSelect').value;
    const duration = document.getElementById('qrDuration').value;

    const res = await fetch('/api/admin/generate-qr', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ classId, duration })
    });

    if (res.ok) {
        const data = await res.json();
        document.getElementById('qrResult').innerHTML = `
            <h6>Scan this QR Code</h6>
            <img src="data:image/png;base64,${data.qrImage}" class="qr-preview">
            <p class="text-muted small">Session ID: ${data.sessionId}</p>
        `;
    }
}

async function addNewClass() {
    const className = document.getElementById('newClassName').value;
    const teacherName = document.getElementById('newTeacherName').value;

    await fetch('/api/admin/classes', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ className, teacherName })
    });

    location.reload();
}

function downloadReport() {
    window.location.href = '/api/admin/report/export';
}

function logout() {
    localStorage.removeItem('admin');
    window.location.href = '/index.html';
}

loadDashboard();
