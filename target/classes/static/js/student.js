let scanner = null;

async function loadStudentDashboard() {
    const student = JSON.parse(localStorage.getItem('student'));
    if (!student) window.location.href = '/index.html';

    // Basic Info
    document.getElementById('welcomeMsg').innerText = `Welcome back, ${student.name}!`;
    document.getElementById('studentIdDisplay').innerText = student.studentId;
    document.getElementById('currentSemesterDisplay').innerText = student.currentSemester || 'Academic Portal';
    document.getElementById('feeStatusDisplay').innerText = student.feeStatus || 'N/A';
    document.getElementById('examResultDisplay').innerText = student.examResults || 'N/A';
    document.getElementById('paymentDisplay').innerText = student.recentPayments || 'N/A';

    // Courses
    const courses = (student.enrolledCourses || '').split(',').map(c => c.trim()).filter(c => c);
    document.getElementById('courseCount').innerText = courses.length;
    document.getElementById('courseChips').innerHTML = courses.map(c => `<span class="course-chip">${c}</span>`).join('');

    // Schedule
    const scheduleItems = (student.weeklySchedule || '').split(';').map(item => {
        const [day, detail] = item.split(':');
        return { day, detail };
    }).filter(i => i.day);
    document.getElementById('scheduleList').innerHTML = scheduleItems.map(item => `
        <div class="schedule-item">
            <div class="fw-bold text-primary">${item.day}</div>
            <div class="text-muted small">${item.detail}</div>
        </div>
    `).join('');

    // GPA Chart & Breakdown
    initGpaChart(student.gpaHistory);

    // Subject-wise Attendance
    const subAtt = (student.subjectAttendance || '').split(',').map(s => {
        const [name, val] = s.split(':');
        return { name: name.trim(), val: val ? val.trim() : '0%' };
    }).filter(s => s.name);

    document.getElementById('subjectAttendanceList').innerHTML = subAtt.map(s => `
        <div class="col-md-6 mb-3">
            <div class="d-flex justify-content-between mb-1">
                <span class="small fw-bold">${s.name}</span>
                <span class="small text-primary fw-bold">${s.val}</span>
            </div>
            <div class="attendance-progress">
                <div class="attendance-progress-bar" style="width: ${s.val}"></div>
            </div>
        </div>
    `).join('') || '<div class="col-12 text-muted small text-center">No subject attendance data available</div>';

    // Load Attendance History
    const res = await fetch(`/api/student/history/${student.id}`);
    const history = await res.json();
    const historyTbody = document.querySelector('#historyTable tbody');
    historyTbody.innerHTML = history.length ? history.map(h => `
        <tr class="animate-fade">
            <td>
                <div class="fw-bold">${new Date(h.timestamp).toLocaleDateString()}</div>
                <div class="text-muted small">${new Date(h.timestamp).toLocaleTimeString()}</div>
            </td>
            <td>${h.qrSession.classModule.className}</td>
            <td><span class="badge rounded-pill bg-success-subtle text-success border border-success px-3">Present</span></td>
        </tr>
    `).join('') : '<tr><td colspan="3" class="text-center py-4 text-muted small">No attendance logs found</td></tr>';
}

function initGpaChart(gpaStr) {
    const ctx = document.getElementById('gpaChart').getContext('2d');
    const data = (gpaStr || '').split(',').map(s => {
        const [label, val] = s.split(':');
        return { label: label.trim(), val: parseFloat(val) };
    }).filter(d => d.label);

    // Populate Breakdown Table
    const breakdownTbody = document.querySelector('#gpaBreakdownTable tbody');
    breakdownTbody.innerHTML = data.map(d => `
        <tr>
            <td class="fw-bold">${d.label}</td>
            <td class="text-end text-primary fw-bold">${d.val.toFixed(2)}</td>
        </tr>
    `).join('') || '<tr><td colspan="2" class="text-center py-2 text-muted small">No GPA history</td></tr>';

    new Chart(ctx, {
        type: 'line',
        data: {
            labels: data.map(d => d.label),
            datasets: [{
                label: 'GPA Score',
                data: data.map(d => d.val),
                borderColor: '#6366f1',
                backgroundColor: 'rgba(99, 102, 241, 0.1)',
                borderWidth: 3,
                fill: true,
                tension: 0.4
            }]
        },
        options: {
            responsive: true,
            plugins: { legend: { display: false } },
            scales: {
                y: { min: 0, max: 4.0, grid: { display: false } },
                x: { grid: { display: false } }
            }
        }
    });
}

function startScanner() {
    scanner = new Instascan.Scanner({ video: document.getElementById('preview') });

    scanner.addListener('scan', function (content) {
        markAttendance(content);
        scanner.stop();
        bootstrap.Modal.getInstance(document.getElementById('scanModal')).hide();
    });

    Instascan.Camera.getCameras().then(function (cameras) {
        if (cameras.length > 0) {
            scanner.start(cameras[0]);
        } else {
            alert('No cameras found.');
        }
    }).catch(function (e) {
        console.error(e);
    });
}

async function markAttendance(qrCodeData) {
    const student = JSON.parse(localStorage.getItem('student'));
    const response = await fetch('/api/student/mark-attendance', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ studentId: student.id, qrCodeData: qrCodeData })
    });

    const result = await response.json();
    alert(result.message || result);
    loadStudentDashboard();
}

document.getElementById('scanModal').addEventListener('shown.bs.modal', function () {
    startScanner();
});

document.getElementById('scanModal').addEventListener('hidden.bs.modal', function () {
    if (scanner) scanner.stop();
});

function logout() {
    localStorage.removeItem('student');
    window.location.href = '/index.html';
}

loadStudentDashboard();
