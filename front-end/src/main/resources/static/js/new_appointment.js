(function () {
    async function loadPatientsOptions() {
        try {
            const response = await fetch('/api/patients', { credentials: 'include' });
            if (!response.ok) {
                window.location.href = '/login';
                return;
            }
            const patients = await response.json();
            const select = document.getElementById('patientId');
            patients.forEach(patient => {
                const option = document.createElement('option');
                option.value = patient.id;
                option.textContent = patient.name;
                select.appendChild(option);
            });
        } catch (err) {
            document.getElementById('errorAppointment').textContent = 'Error cargando lista de pacientes.';
        }
    }

    document.getElementById('appointmentForm').addEventListener('submit', async function (event) {
        event.preventDefault();
        const body = {
            patientId: parseInt(document.getElementById('patientId').value, 10),
            date: document.getElementById('date').value,
            time: document.getElementById('time').value,
            reason: document.getElementById('reason').value,
            veterinarian: document.getElementById('veterinarian').value
        };
        try {
            const response = await fetch('/api/appointments', {
                method: 'POST',
                credentials: 'include',
                headers: csrfHeaders({ 'Content-Type': 'application/json' }),
                body: JSON.stringify(body)
            });
            if (response.status === 401 || response.status === 403) {
                window.location.href = '/login';
                return;
            }
            if (!response.ok) {
                const err = await response.text();
                document.getElementById('errorAppointment').textContent = 'Error: ' + err;
                return;
            }
            window.location.href = '/appointments';
        } catch (err) {
            document.getElementById('errorAppointment').textContent = 'Error al agendar cita.';
        }
    });

    loadPatientsOptions();
})();
