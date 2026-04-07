import axios from 'axios';

const API_URL = 'http://localhost:8080/api';

const api = axios.create({
    baseURL: API_URL,
    headers: {
        'Content-Type': 'application/json',
    },
});

api.interceptors.request.use(
    (config) => {
        const token = localStorage.getItem('token');
        if (token) {
            config.headers.Authorization = `Bearer ${token}`;
        }
        return config;
    },
    (error) => Promise.reject(error)
);

api.interceptors.response.use(
    (response) => response,
    (error) => {
        const errorMessage = error.response?.data?.message || 
                            error.response?.data?.error || 
                            error.message || 
                            'An unexpected error occurred';
        
        if (error.response?.status === 401) {
            localStorage.removeItem('token');
            localStorage.removeItem('user');
            if (window.location.pathname !== '/login') {
                window.location.href = '/login';
            }
        }

        return Promise.reject({ 
            message: errorMessage, 
            status: error.response?.status,
            errorCode: error.response?.data?.errorCode 
        });
    }
);

export const authApi = {
    register: (data) => api.post('/users/register', data),
    login: (data) => api.post('/users/login', data),
};

export const accountApi = {
    create: (data) => api.post('/accounts', data),
    getAll: () => api.get('/accounts'),
    getDetails: (accountNumber) => api.get(`/accounts/${accountNumber}`),
    deposit: (data) => api.post('/accounts/deposit', data),
    withdraw: (data) => api.post('/accounts/withdraw', data),
    transfer: (data) => api.post('/accounts/transfer', data),
};

export default api;
