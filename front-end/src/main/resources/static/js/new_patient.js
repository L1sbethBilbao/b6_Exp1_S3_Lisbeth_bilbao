(function () {
    document.getElementById('patientForm').addEventListener('submit', async function (event) {
        event.preventDefault();
        const body = {
            name: document.getElementById('name').value,
            species: document.getElementById('species').value,
            breed: document.getElementById('breed').value,
            age: parseInt(document.getElementById('age').value, 10),
            owner: document.getElementById('owner').value
        };
        try {
            const response = await fetch('/api/patients', {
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
                document.getElementById('errorPatient').textContent = 'Error: ' + err;
                return;
            }
            window.location.href = '/patients';
        } catch (err) {
            document.getElementById('errorPatient').textContent = 'Error al guardar paciente.';
        }
    });
})();
