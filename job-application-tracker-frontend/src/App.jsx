import ApplicationForm from "./components/ApplicationForm"
import { useEffect, useState } from "react"
import ApplicationCard from "./components/ApplicationCard"

const API_URL = "http://localhost:8080/api/applications"

function getApplicationsFromResponse(data) {
    return Array.isArray(data) ? data : data.content
}

function sortApplicationsNewestFirst(applications) {
    return [...applications].sort((firstApplication, secondApplication) => {
        return secondApplication.id - firstApplication.id
    })
}

function App() {
    const [applications, setApplications] = useState([])
    const [loading, setLoading] = useState(true)
    const [error, setError] = useState("")
    const [selectedApplication, setSelectedApplication] = useState(null)
    const [searchKeyword, setSearchKeyword] = useState("")
    const [statusFilter, setStatusFilter] = useState("")
    const [activeFilter, setActiveFilter] = useState("All applications")
    const savedCount = applications.filter((application) => application.status === "SAVED").length
    const appliedCount = applications.filter((application) => application.status === "APPLIED").length
    const interviewingCount = applications.filter((application) => application.status === "INTERVIEWING").length
    const offerCount = applications.filter((application) => application.status === "OFFER").length
    const rejectedCount = applications.filter((application) => application.status === "REJECTED").length
    const hasActiveFilter = activeFilter !== "All applications"
    const emptyMessage = hasActiveFilter
        ? "No applications match your current search or filter."
        : "No applications yet."

    function loadApplications() {
        setLoading(true)
        setError("")

        fetch(API_URL)
            .then((response) => response.json())
            .then((data) => {
                setApplications(sortApplicationsNewestFirst(getApplicationsFromResponse(data)))
                setLoading(false)
                setActiveFilter("All applications")
            })
            .catch(() => {
                setError("Could not load applications.")
                setLoading(false)
            })
    }

    useEffect(() => {
        fetch(API_URL)
            .then((response) => response.json())
            .then((data) => {
                setApplications(sortApplicationsNewestFirst(getApplicationsFromResponse(data)))
                setLoading(false)
                setActiveFilter("All applications")
            })
            .catch(() => {
                setError("Could not load applications.")
                setLoading(false)
            })
    }, [])

    function handleApplicationSaved() {
        setSelectedApplication(null)
        loadApplications()
    }

    function handleDeleteApplication(id) {
        const shouldDelete = window.confirm("Delete this application?")

        if (!shouldDelete) {
            return
        }

        fetch(`${API_URL}/${id}`, {
            method: "DELETE"
        })
            .then((response) => {
                if (!response.ok) {
                    throw new Error("Could not delete application.")
                }

                loadApplications()
            })
            .catch(() => {
                setError("Could not delete application.")
            })
    }

    function handleEditApplication(application) {
        setSelectedApplication(application)
        window.scrollTo({
            top: 0,
            behavior: "smooth"
        })
    }

    function handleCancelEdit() {
        setSelectedApplication(null)
    }

    function handleSearchSubmit(event) {
        event.preventDefault()

        const keyword = searchKeyword.trim()

        if (keyword === "") {
            loadApplications()
            return
        }

        setLoading(true)
        setError("")

        fetch(`${API_URL}/search?keyword=${encodeURIComponent(keyword)}`)
            .then((response) => response.json())
            .then((data) => {
                setApplications(sortApplicationsNewestFirst(getApplicationsFromResponse(data)))
                setLoading(false)
                setActiveFilter(`Search: ${keyword}`)
            })
            .catch(() => {
                setError("Could not search applications.")
                setLoading(false)
            })
    }

    function handleStatusChange(event) {
        const status = event.target.value
        setStatusFilter(status)

        if (status === "") {
            loadApplications()
            return
        }

        setLoading(true)
        setError("")

        fetch(`${API_URL}/status/${status}`)
            .then((response) => response.json())
            .then((data) => {
                setApplications(sortApplicationsNewestFirst(getApplicationsFromResponse(data)))
                setLoading(false)
                setActiveFilter(`Status: ${status}`)
            })
            .catch(() => {
                setError("Could not filter applications.")
                setLoading(false)
            })
    }

    function handleResetFilters() {
        setSearchKeyword("")
        setStatusFilter("")
        loadApplications()
    }


  return (
      <main>

        <header className="page-header">
            <div>
                <h1>Job Application Tracker</h1>
                <p>Track internship and job applications in one place</p>
            </div>
            <p className="total-count">Total applications: {applications.length}</p>
        </header>

          <section className="stats-grid" aria-label="Application summary">
              <div className="stat-card">
                  <span className="stat-label">Saved</span>
                  <strong>{savedCount}</strong>
              </div>
              <div className="stat-card">
                  <span className="stat-label">Applied</span>
                  <strong>{appliedCount}</strong>
              </div>
              <div className="stat-card">
                  <span className="stat-label">Interviewing</span>
                  <strong>{interviewingCount}</strong>
              </div>
              <div className="stat-card">
                  <span className="stat-label">Offers</span>
                  <strong>{offerCount}</strong>
              </div>
              <div className="stat-card">
                  <span className="stat-label">Rejected</span>
                  <strong>{rejectedCount}</strong>
              </div>
          </section>

          <ApplicationForm
              key={selectedApplication ? selectedApplication.id : "new-application"}
              selectedApplication={selectedApplication}
              onApplicationSaved={handleApplicationSaved}
              onCancelEdit={handleCancelEdit}
          />

        <section>
          <h2>Applications</h2>
            <form className="filters-toolbar" onSubmit={handleSearchSubmit}>
                <label>
                    Search
                    <input
                        type="text"
                        value={searchKeyword}
                        onChange={(event) => setSearchKeyword(event.target.value)}
                        placeholder="Search company, title, location, or notes"
                    />
                </label>

                <label>
                    Status
                    <select value={statusFilter} onChange={handleStatusChange}>
                        <option value="">All statuses</option>
                        <option value="SAVED">Saved</option>
                        <option value="APPLIED">Applied</option>
                        <option value="INTERVIEWING">Interviewing</option>
                        <option value="OFFER">Offer</option>
                        <option value="REJECTED">Rejected</option>
                    </select>
                </label>

                <div className="filter-actions">
                    <button type="submit">Search</button>
                    <button className="secondary-button" type="button" onClick={handleResetFilters}>
                        Reset
                    </button>
                </div>
            </form>

            <p className="active-filter">{activeFilter}</p>

            {loading && <p>Loading applications...</p>}
            {error && <p>{error}</p>}
            {!loading && !error && applications.length === 0 ? (
                <p>{emptyMessage}</p>
            ) : (
                applications.map((application) => (
                    <ApplicationCard
                        key={application.id}
                        application={application}
                        onDelete={handleDeleteApplication}
                        onEdit={handleEditApplication}
                    />
                ))
            )}
        </section>
      </main>
  );

}
export default App;
