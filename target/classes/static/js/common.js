function logout() {
    localStorage.removeItem('student');
    localStorage.removeItem('admin');
    window.location.href = '/index.html';
}

function stopScanner() {
    if (typeof scanner !== 'undefined' && scanner !== null) {
        scanner.stop();
    }
}
