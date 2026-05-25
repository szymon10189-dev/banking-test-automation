import { Fragment, useState } from 'react'

function StatusBadge({ status }) {
  if (!status) return <span className="badge badge-idle">NOT RUN</span>
  return (
    <span className={`badge ${status === 'PASSED' ? 'badge-passed' : 'badge-failed'}`}>
      {status}
    </span>
  )
}

function formatJson(str) {
  try {
    return JSON.stringify(JSON.parse(str), null, 2)
  } catch {
    return str || '—'
  }
}

function TestCaseTable({ testCases, results, runningAll, runningName, onRunOne }) {
  const [expanded, setExpanded] = useState(null)

  const toggle = (name) => setExpanded(prev => prev === name ? null : name)

  if (testCases.length === 0) {
    return <div className="table-wrapper"><div className="empty-state">No test cases found.</div></div>
  }

  return (
    <div className="table-wrapper">
      <table className="test-table">
        <thead>
          <tr>
            <th style={{ width: 32 }}></th>
            <th>Test Case</th>
            <th>Category</th>
            <th>Last Execution</th>
            <th style={{ textAlign: 'center' }}>HTTP</th>
            <th style={{ textAlign: 'center' }}>Time</th>
            <th>Action</th>
          </tr>
        </thead>
        <tbody>
          {testCases.map(tc => {
            const result = results[tc.name]
            const isRunning = runningName === tc.name
            const isExpanded = expanded === tc.name
            const isClickable = !!result
            const rowClass = [
              result ? (result.status === 'PASSED' ? 'row-passed' : 'row-failed') : '',
              isClickable ? 'clickable' : ''
            ].join(' ')

            return (
              <Fragment key={tc.name}>
                <tr
                  className={`test-row ${rowClass}`}
                  onClick={() => isClickable && toggle(tc.name)}
                  style={{ cursor: isClickable ? 'pointer' : 'default' }}
                >
                  <td className="td-chevron">
                    {isClickable && (
                      <i className={`chevron ${isExpanded ? 'open' : ''}`}>›</i>
                    )}
                  </td>
                  <td>
                    <div className="test-name">{tc.name}</div>
                    <div className="test-desc">{tc.description}</div>
                  </td>
                  <td><span className="category-tag">{tc.category}</span></td>
                  <td><StatusBadge status={result?.status} /></td>
                  <td className="td-center">{result?.responseStatus ?? '—'}</td>
                  <td className="td-center">{result ? `${result.executionTimeMs}ms` : '—'}</td>
                  <td>
                    <button
                      className="btn-run"
                      onClick={(e) => { e.stopPropagation(); onRunOne(tc.name) }}
                      disabled={runningAll || isRunning}
                    >
                      {isRunning ? '...' : 'Run'}
                    </button>
                  </td>
                </tr>

                {isExpanded && result && (
                  <tr className="detail-row">
                    <td colSpan={7}>
                      <div className="detail-panel">
                        {result.errorMessage && (
                          <div className="detail-section">
                            <div className="detail-label">Error</div>
                            <pre className="detail-code error-text">{result.errorMessage}</pre>
                          </div>
                        )}
                        <div className="detail-columns">
                          <div className="detail-section">
                            <div className="detail-label">Request Payload</div>
                            <pre className="detail-code">{formatJson(result.requestPayload)}</pre>
                          </div>
                          <div className="detail-section">
                            <div className="detail-label">Response Body</div>
                            <pre className="detail-code">{formatJson(result.responseBody)}</pre>
                          </div>
                        </div>
                      </div>
                    </td>
                  </tr>
                )}
              </Fragment>
            )
          })}
        </tbody>
      </table>
    </div>
  )
}

export default TestCaseTable
