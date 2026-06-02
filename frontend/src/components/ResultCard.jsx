function ResultCard({ result }) {


    const isHealthy =
        result.prediction === "No Failure";

    return (
        <div className="result-card">

            <div className="status-header">

                <div
                    className={
                        isHealthy
                            ? "status-icon healthy"
                            : "status-icon danger"
                    }
                >
                    {isHealthy ? "✓" : "⚠"}
                </div>

                <div>

                    <h3>
                        Prediction Result
                    </h3>

                    <p className="status-text">
                        {result.prediction}
                    </p>

                </div>

            </div>

            <div className="confidence-section">

                <div className="confidence-label">
                    Model Confidence
                </div>

                <div className="confidence-value">
                    {result.confidence}%
                </div>

                <div className="progress-bar">

                    <div
                        className="progress-fill"
                        style={{
                            width:
                                `${result.confidence}%`
                        }}
                    />

                </div>

            </div>

            <div className="recommendation-card">

                <h4>
                    AI Prediction
                </h4>

                <p>
                    {result.prediction}
                </p>

            </div>

        </div>
    );
}

export default ResultCard;