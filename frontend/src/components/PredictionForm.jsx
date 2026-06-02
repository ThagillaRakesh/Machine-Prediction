import { useState } from "react";
import { predictMachineFailure } from "../services/api";
import ResultCard from "./ResultCard";

function PredictionForm() {

    const [loading, setLoading] = useState(false);
    const [result, setResult] = useState(null);
    const [formData, setFormData] = useState({
        airTemperature: 298.1,
        processTemperature: 308.6,
        rotationalSpeed: 1551,
        toolWear: 0,
        torque: 42.8,
        type: "M"
    });

    const handleChange = (e) => {
        setFormData({
            ...formData,
            [e.target.name]: e.target.value
        });
    };

    const handleSubmit = async (e) => {
        e.preventDefault();
        try {
            setLoading(true);
            const response = await predictMachineFailure(formData);

            setResult(response.data);
        } catch (error) {
            console.error(error);
            alert("Prediction failed");
        } finally {
            setLoading(false);
        }
    };

    return (
        <div className="dashboard-container">
            <div className="form-card">
                <h2 className="card-title">Machine Parameters</h2>
                <form onSubmit={handleSubmit}>

                    {/* Machine Information */}
                    <div className="section-header">⚙️ Machine Information</div>
                    <div className="form-grid">
                        <div className="input-group">
                            <label>Type</label>
                            <select
                                name="type"
                                value={formData.type}
                                onChange={handleChange}
                            >
                                <option value="L">L</option>
                                <option value="M">M</option>
                                <option value="H">H</option>
                            </select>
                        </div>

                        <div className="input-group">
                            <label>Tool Wear [min]</label>
                            <input
                                type="number"
                                name="toolWear"
                                value={formData.toolWear}
                                onChange={handleChange}
                            />
                        </div>
                    </div>
                    <div className="divider"></div>

                    {/* Sensor Parameters */}
                    <div className="section-header">🌡️ Sensor Parameters</div>
                    <div className="form-grid">
                        <div className="input-group">
                            <label>Air Temperature [K]</label>
                            <input
                                type="number"
                                step="0.1"
                                name="airTemperature"
                                value={formData.airTemperature}
                                onChange={handleChange}
                            />
                        </div>

                        <div className="input-group">
                            <label>Process Temperature [K]</label>
                            <input
                                type="number"
                                step="0.1"
                                name="processTemperature"
                                value={formData.processTemperature}
                                onChange={handleChange}
                            />
                        </div>

                        <div className="input-group">
                            <label>Rotational Speed [rpm]</label>
                            <input
                                type="number"
                                name="rotationalSpeed"
                                value={formData.rotationalSpeed}
                                onChange={handleChange}
                            />
                        </div>

                        <div className="input-group">
                            <label>Torque [Nm]</label>
                            <input
                                type="number"
                                step="0.1"
                                name="torque"
                                value={formData.torque}
                                onChange={handleChange}
                            />
                        </div>
                    </div>
                    <button
                        type="submit"
                        className="predict-btn"
                        disabled={loading}
                    >
                        {
                            loading
                                ? "Predicting..."
                                : "Predict Failure"
                        }
                    </button>
                </form>
            </div>
            {result && <ResultCard result={result} />}
        </div>
    );
}

export default PredictionForm;