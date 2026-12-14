const patientForm = document.getElementById("patientForm");

patientForm.addEventListener("submit", async function(event) {

    event.preventDefault();

    const patient = {
        firstName: document.getElementById("firstName").value,
        lastName: document.getElementById("lastName").value,
        phoneNumber: document.getElementById("phoneNumber").value,
        email: document.getElementById("email").value
    };

    try {
        const response = await fetch("/api/patients", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(patient)
        });

        if (!response.ok) {
    const errorDetails = await response.text();

    throw new Error(
        `Update failed. Status: ${response.status}. Details: ${errorDetails}`
    );
}

        alert("Patient registered successfully!");

        patientForm.reset();

    } catch (error) {
        alert(error.message);
    }

});

const loadPatientsButton = document.getElementById("loadPatients");

loadPatientsButton.addEventListener("click", async function() {

    try {
        const response = await fetch("/api/patients");

        if (!response.ok) {
            throw new Error("Could not retrieve patients");
        }

        const patients = await response.json();

        const tableBody = document.getElementById("patientTableBody");

        tableBody.innerHTML = "";

       patients.forEach(patient => {
    const row = document.createElement("tr");

    const idCell = document.createElement("td");
    idCell.textContent = patient.id;

    const firstNameCell = document.createElement("td");
    firstNameCell.textContent = patient.firstName;

    const lastNameCell = document.createElement("td");
    lastNameCell.textContent = patient.lastName;

    const phoneCell = document.createElement("td");
    phoneCell.textContent = patient.phoneNumber;

    const emailCell = document.createElement("td");
    emailCell.textContent = patient.email;

    const actionsCell = document.createElement("td");
    const editButton = document.createElement("button");
editButton.textContent = "Edit";

editButton.addEventListener("click", async function() {

    const firstName = prompt("Enter first name:", patient.firstName);
    if (firstName === null) return;

    const lastName = prompt("Enter last name:", patient.lastName);
    if (lastName === null) return;

    const phoneNumber = prompt("Enter phone number:", patient.phoneNumber);
    if (phoneNumber === null) return;

    const email = prompt("Enter email:", patient.email);
    if (email === null) return;

    const updatedPatient = {
        firstName,
        lastName,
        phoneNumber,
        email
    };

    try {
        const response = await fetch(`/api/patients/${patient.id}`, {
            method: "PUT",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(updatedPatient)
        });

        if (!response.ok) {
    const errorDetails = await response.text();

    throw new Error(
        `Update failed. Status: ${response.status}. Details: ${errorDetails}`
    );
}

        alert("Patient updated successfully!");
        loadPatientsButton.click();

    } catch (error) {
        alert(error.message);
    }
});
    const deleteButton = document.createElement("button");

    deleteButton.textContent = "Delete";

    deleteButton.addEventListener("click", async function() {
        const confirmDelete = confirm(
            `Are you sure you want to delete ${patient.firstName} ${patient.lastName}?`
        );

        if (!confirmDelete) {
            return;
        }

        try {
            const deleteResponse = await fetch(`/api/patients/${patient.id}`, {
                method: "DELETE"
            });

            if (!deleteResponse.ok) {
                throw new Error("Could not delete patient.");
            }

            alert("Patient deleted successfully!");

            loadPatientsButton.click();

        } catch (error) {
            alert(error.message);
        }
    });

    actionsCell.appendChild(editButton);
actionsCell.appendChild(deleteButton);

    row.appendChild(idCell);
    row.appendChild(firstNameCell);
    row.appendChild(lastNameCell);
    row.appendChild(phoneCell);
    row.appendChild(emailCell);
    row.appendChild(actionsCell);

    tableBody.appendChild(row);
});

    } catch (error) {
        alert(error.message);
    }

});

// LOAD REGISTERED PATIENTS INTO THE DROPDOWN

const appointmentPatient = document.getElementById("appointmentPatient");

async function loadPatientOptions() {
    try {
        const response = await fetch("/api/patients");

        if (!response.ok) {
            throw new Error("Could not load patients.");
        }

        const patients = await response.json();

        appointmentPatient.innerHTML =
            '<option value="">Choose a patient</option>';

        patients.forEach(patient => {
            const option = document.createElement("option");

            option.value = patient.id;
            option.textContent =
                `${patient.firstName} ${patient.lastName}`;

            appointmentPatient.appendChild(option);
        });

    } catch (error) {
        alert(error.message);
    }
}

loadPatientOptions();


// BOOK AN APPOINTMENT

const appointmentForm =
    document.getElementById("appointmentForm");

appointmentForm.addEventListener("submit", async function(event) {

    event.preventDefault();

    const appointment = {
        appointmentDate:
            document.getElementById("appointmentDate").value,

        appointmentTime:
            document.getElementById("appointmentTime").value,

        reason:
            document.getElementById("appointmentReason").value,

        patient: {
            id: Number(appointmentPatient.value)
        }
    };

    try {
        const response = await fetch("/api/appointments", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(appointment)
        });

        if (!response.ok) {
            const errorDetails = await response.text();
            throw new Error(
                `Booking failed: ${response.status}. ${errorDetails}`
            );
        }

        alert("Appointment booked successfully!");

        appointmentForm.reset();

        loadAppointmentsButton.click();

    } catch (error) {
        alert(error.message);
         if (errorMessage.includes("400")) {
        alert("This appointment time is already booked. Please choose another time.");
    } else {
        alert("Booking failed. Please try again.");
    }
}
    });


// VIEW SCHEDULED APPOINTMENTS

const loadAppointmentsButton =
    document.getElementById("loadAppointments");
const appointmentDateInput =
    document.getElementById("appointmentDate");

const today = new Date();

const localToday =
    `${today.getFullYear()}-${String(today.getMonth() + 1).padStart(2, "0")}-${String(today.getDate()).padStart(2, "0")}`;

appointmentDateInput.min = localToday;
loadAppointmentsButton.addEventListener("click", async function() {

    try {
        const response = await fetch("/api/appointments");

        if (!response.ok) {
            throw new Error("Could not retrieve appointments.");
        }

        const appointments = await response.json();

        const tableBody =
            document.getElementById("appointmentTableBody");

        tableBody.innerHTML = "";
appointments.forEach(appointment => {

    const row = document.createElement("tr");

    const values = [
        appointment.id,
        `${appointment.patient.firstName} ${appointment.patient.lastName}`,
        appointment.appointmentDate,
        appointment.appointmentTime,
        appointment.reason,
        appointment.status
    ];

    values.forEach(value => {
        const cell = document.createElement("td");
        cell.textContent = value ?? "";
        row.appendChild(cell);
    });

    const actionsCell = document.createElement("td");

const editButton = document.createElement("button");
editButton.textContent = "Edit";

editButton.addEventListener("click", async function() {

    const appointmentDate = prompt(
        "Enter new appointment date (YYYY-MM-DD):",
        appointment.appointmentDate
    );

    if (appointmentDate === null) return;

    const appointmentTime = prompt(
        "Enter new appointment time (HH:MM):",
        appointment.appointmentTime
    );

    if (appointmentTime === null) return;

    const reason = prompt(
        "Enter new reason for appointment:",
        appointment.reason
    );

    if (reason === null) return;

    const updatedAppointment = {
        appointmentDate,
        appointmentTime,
        reason
    };

    try {
        const response = await fetch(
            `/api/appointments/${appointment.id}`,
            {
                method: "PUT",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify(updatedAppointment)
            }
        );

        if (!response.ok) {
            const errorDetails = await response.text();
            throw new Error(
                `Update failed. Status: ${response.status}. Details: ${errorDetails}`
            );
        }

        alert("Appointment updated successfully!");
        loadAppointmentsButton.click();

    } catch (error) {
        alert(error.message);
    }
});

    const cancelButton = document.createElement("button");
    cancelButton.textContent = "Cancel";

    cancelButton.addEventListener("click", async function() {

        const confirmCancel = confirm(
            "Are you sure you want to cancel this appointment?"
        );

        if (!confirmCancel) {
            return;
        }

        try {
            const deleteResponse = await fetch(
                `/api/appointments/${appointment.id}`,
                {
                    method: "DELETE"
                }
            );

           if (!deleteResponse.ok) {
    const errorDetails = await deleteResponse.text();

    throw new Error(
        `Cancellation failed. Status: ${deleteResponse.status}. Details: ${errorDetails}`
    );
}

            alert("Appointment cancelled successfully!");

            loadAppointmentsButton.click();

        } catch (error) {
            alert(error.message);
        }
    });

    actionsCell.appendChild(editButton);
actionsCell.appendChild(cancelButton);
    row.appendChild(actionsCell);

    tableBody.appendChild(row);
    });    } catch (error) {
        alert(error.message);
    }

});// End of the appointment loading event listener

loadAppointmentsButton.click(); // Load appointments when the page opens