import { useState } from "react"

const initialFormData = {
    companyName: "",
    jobTitle: "",
    location: "",
    jobUrl: "",
    status: "SAVED",
    dateApplied: "",
    deadline: "",
    notes: ""
}

function getInitialFormData(selectedApplication) {
    if (!selectedApplication) {
        return initialFormData
    }

    return {
        companyName: selectedApplication.companyName || "",
        jobTitle: selectedApplication.jobTitle || "",
        location: selectedApplication.location || "",
        jobUrl: selectedApplication.jobUrl || "",
        status: selectedApplication.status || "SAVED",
        dateApplied: selectedApplication.dateApplied || "",
        deadline: selectedApplication.deadline || "",
        notes: selectedApplication.notes || ""
    }
}

function ApplicationForm({ selectedApplication, onApplicationSaved, onCancelEdit }) {
    const [formData, setFormData] = useState(() => getInitialFormData(selectedApplication))
    const [submitting, setSubmitting] = useState(false)
    const [submitError, setSubmitError] = useState("")
    const isEditing = selectedApplication !== null

    function handleChange(event) {
        const { name, value } = event.target

        setFormData({
            ...formData,
            [name]: value
        })
    }

    function handleSubmit(event) {
        event.preventDefault()
        setSubmitting(true)
        setSubmitError("")

        const url = isEditing
            ? `http://localhost:8080/api/applications/${selectedApplication.id}`
            : "http://localhost:8080/api/applications"

        const method = isEditing ? "PUT" : "POST"

        fetch(url, {
            method: method,
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(formData)
        })
            .then((response) => {
                if (!response.ok) {
                    throw new Error("Could not create application.")
                }

                return response.json()
            })
            .then(() => {
                setFormData(initialFormData)
                onApplicationSaved()
            })
            .catch(() => {
                setSubmitError("Could not save application.")
            })
            .finally(() => {
                setSubmitting(false)
            })
    }

    function handleCancel() {
        setFormData(initialFormData)
        setSubmitError("")
        onCancelEdit()
    }

    return (
        <form onSubmit={handleSubmit}>
            <h2>{isEditing ? "Edit Application" : "Add Application"}</h2>

            <label>
                Company Name
                <input
                    type="text"
                    name="companyName"
                    value={formData.companyName}
                    onChange={handleChange}
                    required
                />
            </label>

            <label>
                Job Title
                <input
                    type="text"
                    name="jobTitle"
                    value={formData.jobTitle}
                    onChange={handleChange}
                    required
                />
            </label>

            <label>
                Location
                <input
                    type="text"
                    name="location"
                    value={formData.location}
                    onChange={handleChange}
                />
            </label>

            <label>
                Job URL
                <input
                    type="url"
                    name="jobUrl"
                    value={formData.jobUrl}
                    onChange={handleChange}
                />
            </label>

            <label>
                Status
                <select name="status" value={formData.status} onChange={handleChange}>
                    <option value="SAVED">Saved</option>
                    <option value="APPLIED">Applied</option>
                    <option value="INTERVIEWING">Interviewing</option>
                    <option value="OFFER">Offer</option>
                    <option value="REJECTED">Rejected</option>
                </select>
            </label>

            <label>
                Date Applied
                <input
                    type="date"
                    name="dateApplied"
                    value={formData.dateApplied}
                    onChange={handleChange}
                />
            </label>

            <label>
                Deadline
                <input
                    type="date"
                    name="deadline"
                    value={formData.deadline}
                    onChange={handleChange}
                />
            </label>

            <label>
                Notes
                <textarea
                    name="notes"
                    value={formData.notes}
                    onChange={handleChange}
                />
            </label>

            {submitError && <p className="error-message">{submitError}</p>}

            <div className="form-actions">
                <button type="submit" disabled={submitting}>
                    {submitting
                        ? "Saving..."
                        : isEditing
                            ? "Update Application"
                            : "Add Application"}
                </button>

                {isEditing && (
                    <button className="secondary-button" type="button" onClick={handleCancel}>
                        Cancel
                    </button>
                )}
            </div>
        </form>
    )
}

export default ApplicationForm
