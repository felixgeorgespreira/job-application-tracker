
function ApplicationCard({ application, onDelete, onEdit }) {
    return (
        <article>
            <div className="card-header">
                <div>
                    <h3>{application.companyName}</h3>
                    <p className="job-title">{application.jobTitle}</p>
                </div>
                <span className={`status-badge status-${application.status.toLowerCase()}`}>
                    {application.status}
                </span>
            </div>

            <div className="application-details">
                {application.location && (
                    <p><strong>Location:</strong> {application.location}</p>
                )}
                {application.dateApplied && (
                    <p><strong>Date applied:</strong> {application.dateApplied}</p>
                )}
                {application.deadline && (
                    <p><strong>Deadline:</strong> {application.deadline}</p>
                )}
                {application.notes && (
                    <p><strong>Notes:</strong> {application.notes}</p>
                )}
            </div>

            <div className="card-actions">
                {application.jobUrl && (
                    <a href={application.jobUrl} target="_blank" rel="noreferrer">
                        View Job
                    </a>
                )}
                <button
                    className="edit-button"
                    type="button"
                    onClick={() => onEdit(application)}
                >
                    Edit
                </button>
                <button
                    className="delete-button"
                    type="button"
                    onClick={() => onDelete(application.id)}
                >
                    Delete
                </button>
            </div>
        </article>
    )
}

export default ApplicationCard
