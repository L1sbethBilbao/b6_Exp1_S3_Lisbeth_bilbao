(function () {
    async function loadPatients() {
        try {
            const response = await fetch('/api/patients', { credentials: 'include' });
            if (response.status === 401 || response.status === 403) {
                window.location.href = '/login';
                return;
            }
            const patients = await response.json();
            const tbody = document.getElementById('patientsTableBody');
            tbody.innerHTML = '';
            if (!patients.length) {
                tbody.innerHTML = '<tr><td colspan="6">No hay pacientes registrados.</td></tr>';
                return;
            }
            patients.forEach(patient => {
                const row = document.createElement('tr');
                row.innerHTML = '<td>' + patient.id + '</td><td>' + patient.name + '</td><td>' + patient.species + '</td><td>' + patient.breed + '</td><td>' + patient.age + '</td><td>' + patient.owner + '</td>';
                tbody.appendChild(row);
            });
        } catch (error) {
            document.getElementById('patientsTableBody').innerHTML = '<tr><td colspan="6">Error cargando pacientes.</td></tr>';
        }
    }
    loadPatients();
})();
