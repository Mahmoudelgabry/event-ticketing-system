const gatewayUrl = 'http://localhost:8080';



document.getElementById('registerForm').addEventListener('submit', async (e) => {
    e.preventDefault();
    const registration = {
        eventId: parseInt(document.getElementById('eventId').value),
        participantName: document.getElementById('participantName').value,
        participantEmail: document.getElementById('participantEmail').value
    };

    const response = await fetch(`${gatewayUrl}/registrations`, {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json',
        },

        body: JSON.stringify(registration)

    });
    
    if (response.ok) {
        showMessage("✅ Registered successfully!");
        loadParticipantEvents(); // تحديث الجدول لو بتحمله
    } else {
        const errorText = await response.text(); // نقرأ الخطأ من السيرفر
        showMessage(`❌ Failed to register: ${errorText}`, false);
    }
    
    
});

// Load Upcoming Events
async function loadParticipantEvents() {
    const res = await fetch(`${gatewayUrl}/events/upcoming`);
    const events = await res.json();
    const eventsList = document.getElementById('participantEventsList');
    eventsList.innerHTML = '';

    events.forEach(event => {
        const div = document.createElement('div');
        div.className = 'event';
        div.innerHTML = `
            <h3>${event.title} (ID: ${event.id})</h3>
            <p>${event.description}</p>
            <p><strong>Date:</strong> ${event.eventDate}</p>
            <p><strong>Total Seats:</strong> ${event.totalSeats}</p>
            <p><strong>Available Seats:</strong> ${event.availableSeats}</p>
            <p><strong>Status:</strong> ${event.status}</p>
        `;
        eventsList.appendChild(div);
    });
}

function showMessage(message, success = true) {
    const msgBox = document.getElementById('messageBox');
    msgBox.textContent = message;
    msgBox.style.padding = '10px';
    msgBox.style.borderRadius = '6px';
    msgBox.style.marginTop = '10px';
    msgBox.style.color = 'white';
    msgBox.style.backgroundColor = success ? '#28a745' : '#dc3545';
}


// Initial load
loadParticipantEvents();
