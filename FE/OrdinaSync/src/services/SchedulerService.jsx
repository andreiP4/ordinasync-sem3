import axios from 'axios';

const BASE_URL = 'http://localhost:8080';

const SchedulerService = {
    getOwnSchedule: async (token, date1, date2) =>{
        try {
            const response = await axios.get(`${BASE_URL}/schedule`, {
              headers : {
                'Authorization': `Bearer ${token}`
              },
              params: {
                startTime : date1,
                endTime : date2
              }
            });
            return response;
        }catch (error) {
            console.error("An error occurred:", error);
            throw error;
        }      
    },

    getUserSchedule: async (username, token, date1, date2) => {
        try {
          const response = await axios.get(`${BASE_URL}/schedule/${username}`, {
            headers : {
              'Authorization': `Bearer ${token}`
            },
            params: {
              startTime : date1,
              endTime : date2
            }
          });
          return response;
        } catch (error) {
          console.error("An error occurred:", error);
          throw error;
        }
    },

    postSchedule: async (scheduleData, token) =>{
        try{
          const response = await axios.post(`${BASE_URL}/schedule/create`, scheduleData, {
            headers : {
              'Authorization': `Bearer ${token}`
            }
          });
          return response;
        } catch (error){
          console.error("An error occurred:", error);
          throw error;
        }
    },

    joinSchedule: async (joinScheduleData, token) => {
        try {
            const response = await axios.post(`${BASE_URL}/schedule/join`, joinScheduleData, {
                headers: {
                    'Authorization': `Bearer ${token}`
                }
            });
            return response;
        } catch (error) {
            console.error("An error occurred:", error);
            throw error;
        }
    },


    leaveSchedule: async (leaveScheduleData, token) => {
        try {
            const response = await axios.delete(`${BASE_URL}/schedule/leave`, {
                data: leaveScheduleData, // Pass the data as an object
                headers: {
                    'Authorization': `Bearer ${token}`
                }
            });
            return response;
        } catch (error) {
            console.error("An error occurred:", error);
            throw error;
        }
    }
}

export default SchedulerService