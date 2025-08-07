const gatewayUrl = 'http://localhost:8080';



document.getElementById('createEventForm').addEventListener('submit', async (e) => {
    e.preventDefault();
    const event = {
        title: document.getElementById('title').value,
        description: document.getElementById('description').value,
        eventDate: document.getElementById('eventDate').value,
        totalSeats: parseInt(document.getElementById('totalSeats').value)
    };
    
    const response = await fetch(`${gatewayUrl}/events`, {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify(event)
    });

    if (response.ok) {
        alert('Event Created Successfully!');
        loadEvents();
    } else {
        alert('Failed to create event.');
    }
});

// Load Upcoming Events
async function loadEvents() {
    const res = await fetch(`${gatewayUrl}/events/upcoming`);
    const events = await res.json();
    const eventsList = document.getElementById('eventsList');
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

            <button onclick="cancelEvent(${event.id})">Cancel Event</button>
            <button onclick="rescheduleEvent(${event.id})">Reschedule Event</button>
            <button onclick="viewParticipants(${event.id})">View Participants</button>
        `;
        eventsList.appendChild(div);
    });
}

// Cancel Event
async function cancelEvent(id) {
    const res = await fetch(`${gatewayUrl}/events/${id}/cancel`, { method: 'PUT' });
    if (res.ok) {
        alert('Event Canceled Successfully!');
        loadEvents();
    }
}

// Reschedule Event
async function rescheduleEvent(id) {
    const newDate = prompt('Enter new date (YYYY-MM-DD):');
    if (newDate) {
        const res = await fetch(`${gatewayUrl}/events/${id}/reschedule?newDate=${newDate}`, { method: 'PUT' });
        if (res.ok) {
            alert('Event Rescheduled Successfully!');
            loadEvents();
        }
    }
}

// View Participants
async function viewParticipants(eventId) {
    const res = await fetch(`${gatewayUrl}/registrations/event/${eventId}`);
    const participants = await res.json();
    if (participants.length > 0) {
        let message = `Participants for Event ID ${eventId}:\n\n`;
        participants.forEach(p => {
            message += `- ${p.participantName} (${p.participantEmail})\n`;
        });
        alert(message);
    } else {
        alert('No participants registered yet.');
    }
}

// Initial load
loadEvents();
