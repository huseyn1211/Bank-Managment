import React, { useState, useEffect } from 'react';
import { accountApi } from '../api/api';
import { useNavigate } from 'react-router-dom';

const Dashboard = () => {
    const [user, setUser] = useState(null);
    const [amount, setAmount] = useState('');
    const [targetAccount, setTargetAccount] = useState('');
    const [accountNumber, setAccountNumber] = useState('');
    const [loading, setLoading] = useState(false);
    const [message, setMessage] = useState({ type: '', text: '' });
    const navigate = useNavigate();

    useEffect(() => {
        const savedUser = localStorage.getItem('user');
        if (!savedUser) {
            navigate('/login');
        } else {
            setUser(JSON.parse(savedUser));
        }
    }, [navigate]);

    const showMessage = (type, text) => {
        setMessage({ type, text });
        setTimeout(() => setMessage({ type: '', text: '' }), 5000);
    };

    const handleAction = async (type) => {
        if (!accountNumber || !amount) {
            showMessage('error', 'Please fill in all required fields');
            return;
        }

        setLoading(true);
        setMessage({ type: '', text: '' });

        try {
            if (type === 'deposit') {
                await accountApi.deposit({ accountNumber, amount: parseFloat(amount) });
                showMessage('success', 'Deposit successful!');
            } else if (type === 'withdraw') {
                await accountApi.withdraw({ accountNumber, amount: parseFloat(amount) });
                showMessage('success', 'Withdrawal successful!');
            } else if (type === 'transfer') {
                if (!targetAccount) {
                    showMessage('error', 'Please enter target account number');
                    return;
                }
                await accountApi.transfer({ 
                    fromAccountNumber: accountNumber, 
                    toAccountNumber: targetAccount, 
                    amount: parseFloat(amount) 
                });
                showMessage('success', 'Transfer successful!');
            }
            setAmount('');
        } catch (err) {
            showMessage('error', err.message || 'Operation failed');
        } finally {
            setLoading(false);
        }
    };

    const handleLogout = () => {
        localStorage.clear();
        navigate('/login');
    };

    if (!user) return <div style={styles.loading}>Loading...</div>;

    return (
        <div style={styles.container}>
            <div style={styles.header}>
                <div>
                    <h1 style={styles.welcome}>Welcome, {user.name}!</h1>
                    <p style={styles.info}>FIN: {user.fin} | Email: {user.email}</p>
                </div>
                <button onClick={handleLogout} style={styles.logoutBtn}>
                    Logout
                </button>
            </div>

            {message.text && (
                <div style={{
                    ...styles.message,
                    backgroundColor: message.type === 'success' ? '#d4edda' : '#f8d7da',
                    color: message.type === 'success' ? '#155724' : '#721c24',
                }}>
                    {message.text}
                </div>
            )}

            <div style={styles.card}>
                <h3 style={styles.cardTitle}>Account Operations</h3>
                
                <div style={styles.inputGroup}>
                    <label style={styles.label}>Your Account Number</label>
                    <input 
                        type="text" 
                        placeholder="Enter your account number" 
                        value={accountNumber} 
                        onChange={(e) => setAccountNumber(e.target.value)}
                        style={styles.input}
                        disabled={loading}
                    />
                </div>

                <div style={styles.inputGroup}>
                    <label style={styles.label}>Amount</label>
                    <input 
                        type="number" 
                        placeholder="Enter amount" 
                        value={amount} 
                        onChange={(e) => setAmount(e.target.value)}
                        style={styles.input}
                        min="0"
                        step="0.01"
                        disabled={loading}
                    />
                </div>
                
                <div style={styles.buttonGroup}>
                    <button 
                        onClick={() => handleAction('deposit')} 
                        style={{...styles.actionBtn, backgroundColor: '#28a745'}}
                        disabled={loading}
                    >
                        {loading ? '...' : 'Deposit'}
                    </button>
                    <button 
                        onClick={() => handleAction('withdraw')} 
                        style={{...styles.actionBtn, backgroundColor: '#ffc107', color: '#000'}}
                        disabled={loading}
                    >
                        {loading ? '...' : 'Withdraw'}
                    </button>
                </div>

                <hr style={styles.divider} />

                <h4 style={styles.subTitle}>Transfer Money</h4>
                <div style={styles.inputGroup}>
                    <label style={styles.label}>Target Account Number</label>
                    <input 
                        type="text" 
                        placeholder="Enter target account number" 
                        value={targetAccount} 
                        onChange={(e) => setTargetAccount(e.target.value)}
                        style={styles.input}
                        disabled={loading}
                    />
                </div>
                <button 
                    onClick={() => handleAction('transfer')} 
                    style={{...styles.actionBtn, backgroundColor: '#007bff', width: '100%'}}
                    disabled={loading}
                >
                    {loading ? 'Processing...' : 'Send Money'}
                </button>
            </div>
        </div>
    );
};

const styles = {
    container: {
        maxWidth: '600px',
        margin: '0 auto',
        padding: '20px',
    },
    header: {
        display: 'flex',
        justifyContent: 'space-between',
        alignItems: 'center',
        marginBottom: '20px',
        padding: '20px',
        backgroundColor: 'white',
        borderRadius: '8px',
        boxShadow: '0 2px 10px rgba(0,0,0,0.1)',
    },
    welcome: {
        margin: '0 0 5px 0',
        color: '#333',
    },
    info: {
        margin: 0,
        color: '#666',
        fontSize: '14px',
    },
    logoutBtn: {
        padding: '10px 20px',
        backgroundColor: '#dc3545',
        color: 'white',
        border: 'none',
        borderRadius: '4px',
        cursor: 'pointer',
    },
    message: {
        padding: '15px',
        borderRadius: '4px',
        marginBottom: '20px',
        textAlign: 'center',
    },
    card: {
        backgroundColor: 'white',
        padding: '25px',
        borderRadius: '8px',
        boxShadow: '0 2px 10px rgba(0,0,0,0.1)',
    },
    cardTitle: {
        marginTop: 0,
        marginBottom: '20px',
        color: '#333',
    },
    inputGroup: {
        marginBottom: '15px',
    },
    label: {
        display: 'block',
        marginBottom: '5px',
        color: '#555',
        fontSize: '14px',
    },
    input: {
        width: '100%',
        padding: '12px',
        borderRadius: '4px',
        border: '1px solid #ddd',
        fontSize: '14px',
        boxSizing: 'border-box',
    },
    buttonGroup: {
        display: 'flex',
        gap: '10px',
    },
    actionBtn: {
        flex: 1,
        padding: '12px',
        color: 'white',
        border: 'none',
        borderRadius: '4px',
        fontSize: '14px',
        cursor: 'pointer',
    },
    divider: {
        margin: '25px 0',
        border: 'none',
        borderTop: '1px solid #eee',
    },
    subTitle: {
        marginBottom: '15px',
        color: '#333',
    },
    loading: {
        display: 'flex',
        justifyContent: 'center',
        alignItems: 'center',
        minHeight: '100vh',
        fontSize: '18px',
    },
};

export default Dashboard;
