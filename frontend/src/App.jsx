import { useState, useEffect } from 'react'
import axios from 'axios'
import TestCaseTable from './components/TestCaseTable'
import './App.css'

const API = 'http://localhost:8080'

function App() {
  const [testCases, setTestCases] = useState([])
  const [results, setResults] = useState({})
  const [runningAll, setRunningAll] = useState(false)
  const [runningName, setRunningName] = useState(null)
  const [search, setSearch] = useState('')
  const [activeCategory, setActiveCategory] = useState('All')

  useEffect(() => {
    axios.get(`${API}/api/test-cases`).then(res => setTestCases(res.data))
  }, [])

  const handleRunAll = async () => {
    setRunningAll(true)
    try {
      const res = await axios.post(`${API}/api/test-cases/run-all`)
      const mapped = {}
      res.data.forEach(r => { mapped[r.name] = r })
      setResults(mapped)
    } finally {
      setRunningAll(false)
    }
  }

  const handleRunOne = async (name) => {
    setRunningName(name)
    try {
      const res = await axios.post(`${API}/api/test-cases/${encodeURIComponent(name)}/run`)
      setResults(prev => ({ ...prev, [name]: res.data }))
    } finally {
      setRunningName(null)
    }
  }

  const categories = ['All', ...Array.from(new Set(testCases.map(tc => tc.category)))]

  const filtered = testCases.filter(tc => {
    const matchesSearch = tc.name.toLowerCase().includes(search.toLowerCase())
    const matchesCategory = activeCategory === 'All' || tc.category === activeCategory
    return matchesSearch && matchesCategory
  })

  const passed = Object.values(results).filter(r => r.status === 'PASSED').length
  const failed = Object.values(results).filter(r => r.status === 'FAILED').length
  const hasResults = Object.keys(results).length > 0

  return (
    <>
      <div className="hero">
        <div className="hero-inner">
          <div className="header-brand">
            <div className="brand-icon">
              <svg width="28" height="28" viewBox="0 0 28 28" fill="none">
                <path d="M2 11L14 3L26 11H2Z" fill="white"/>
                <rect x="4"  y="12" width="3" height="9" rx="1" fill="white"/>
                <rect x="9"  y="12" width="3" height="9" rx="1" fill="white"/>
                <rect x="14" y="12" width="3" height="9" rx="1" fill="white"/>
                <rect x="19" y="12" width="3" height="9" rx="1" fill="white"/>
                <rect x="2"  y="21" width="24" height="3" rx="1" fill="white"/>
              </svg>
            </div>
            <div className="brand-text">
              <h1>Banking API Test Automation</h1>
              <p className="brand-subtitle">Builder Pattern · WireMock · REST Assured</p>
            </div>
          </div>
          <button className="btn-run-all" onClick={handleRunAll} disabled={runningAll || !!runningName}>
            {runningAll ? 'Running...' : 'Run All Tests'}
          </button>
        </div>
      </div>

      <div className="app">
        {hasResults && (
          <div className="summary">
            <span className="summary-pill total">{passed + failed} total</span>
            <span className="summary-pill passed">{passed} passed</span>
            <span className="summary-pill failed">{failed} failed</span>
          </div>
        )}

        <div className="toolbar">
          <input
            className="search-input"
            type="text"
            placeholder="Search test cases..."
            value={search}
            onChange={e => setSearch(e.target.value)}
          />
          <div className="category-filters">
            {categories.map(cat => (
              <button
                key={cat}
                className={`filter-btn ${activeCategory === cat ? 'active' : ''}`}
                onClick={() => setActiveCategory(cat)}
              >
                {cat}
              </button>
            ))}
          </div>
        </div>

        <TestCaseTable
          testCases={filtered}
          results={results}
          runningAll={runningAll}
          runningName={runningName}
          onRunOne={handleRunOne}
        />
      </div>
    </>
  )
}

export default App
