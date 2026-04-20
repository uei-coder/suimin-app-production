import { useEffect, useState } from 'react'

function App() {
  const [records, setRecords] = useState([]);

  useEffect(() => {
    // JavaのAPIを叩く
    fetch('http://localhost:8080/api/sleep')
      .then(res => res.json())
      .then(data => setRecords(data))
      .catch(err => console.error("データ取得に失敗:", err));
  }, []);

  return (
    <div style={{ padding: '20px' }}>
      <h1>睡眠管理システム (React版)</h1>
      
      {records.length > 0 ? (
        <table border="1" style={{ width: '100%', borderCollapse: 'collapse', textAlign: 'left' }}>
          <thead style={{ backgroundColor: '#eee' }}>
            <tr>
              <th>日付</th>
              <th>就寝</th>
              <th>起床</th>
              <th>スコア</th>
            </tr>
          </thead>
          <tbody>
            {records.map(record => (
              <tr key={record.id}>
                <td>{record.sleepDate}</td>
                <td>{record.startTime}</td>
                <td>{record.endTime}</td>
                <td>{record.feelingScore}</td>
              </tr>
            ))}
          </tbody>
        </table>
      ) : (
        <p>データが読み込めないか、まだ登録されていません。</p>
      )}
    </div>
  )
}

export default App