import React, { useState, useEffect } from 'react';
import IconButton from '@mui/material/IconButton';
import DeleteIcon from '@mui/icons-material/Delete';
import EditIcon from '@mui/icons-material/Edit';
import Box from '@mui/material/Box';
import Card from '@mui/material/Card';
import CardContent from '@mui/material/CardContent';
import Typography from '@mui/material/Typography';
import Checkbox from '@mui/material/Checkbox';
import axios from 'axios';
import Chip from '@mui/material/Chip';
import '@fontsource/poppins/400.css';
import ModalDelete from '../modal/ModalDelete';

export default function ToDoCard() {
    const [tasks, setTasks] = useState([]);

    useEffect(() => {
        const fetchTasks = async () => {
            try {
                const response = await axios.get('http://localhost:8080/api/tasks');
                setTasks(response.data);
            } catch (error) {
                console.error('Erro ao buscar os todos:', error);
            }
        };

        fetchTasks();
    }, []);

    const handleCheckboxChange = async (taskId, currentStatus) => {
        try {
            const response = await axios.patch(`http://localhost:8080/api/task/${taskId}`, {
                isCompleted: !currentStatus
            });
            if (response.status === 200) {
                setTasks(prevTasks => prevTasks.map(task =>
                    task.id === taskId ? { ...task, isCompleted: !currentStatus } : task
                ));
            }
        } catch (error) {
            console.error('Erro ao atualizar a tarefa:', error);
        }
    };

    return (
        <div style={{ marginTop: '30px' }}>
            {tasks.map(task => (
                <Card key={task.id} sx={{
                    display: 'flex',
                    width: '50%',
                    margin: 'auto',
                    marginTop: '10px',
                    marginBottom: '10px',
                    minHeight: '60px',
                    alignItems: 'center',
                    backgroundColor: '#f5f5f5',
                    boxShadow: '0 2px 4px rgba(0,0,0,0.1)',
                    borderRadius: '8px'
                }}>
                    <Box sx={{ display: 'flex', flexDirection: 'row', flex: '1 0 auto' }}>
                        <CardContent sx={{
                            flex: '1 0 auto',
                            padding: '8px 16px',
                            '&:last-child': { paddingBottom: '8px' }
                        }}>
                            <Box sx={{ display: 'flex', alignItems: 'center', justifyContent: 'space-around' }}>
                                <Checkbox
                                    color="primary"
                                    checked={task.isCompleted}
                                    onChange={() => handleCheckboxChange(task.id, task.isCompleted)}
                                />
                                <Box sx={{
                                    display: 'flex',
                                    flexDirection: 'column',
                                    alignItems: 'flex-start',
                                    marginLeft: '10px',
                                    textDecoration: task.isCompleted ? 'line-through' : 'none'
                                }}>
                                    <Typography
                                        variant="subtitle1"
                                        component="div"
                                        style={{ fontFamily: 'Poppins, sans-serif' }}
                                    >
                                        {task.description}
                                    </Typography>
                                    <Typography
                                        variant="caption"
                                        color="text.secondary"
                                        component="div"
                                        style={{ fontFamily: 'Poppins, sans-serif' }}
                                    >
                                        {task.date}
                                    </Typography>
                                </Box>
                                <Box sx={{ display: 'flex', flexDirection: 'column', alignItems: 'center', marginLeft: '10px' }}>
                                    <Typography variant="subtitle2" component="div" style={{ fontFamily: 'Poppins, sans-serif' }}>
                                        Priority
                                    </Typography>
                                    <Typography variant="caption" color="error" component="div" style={{ fontFamily: 'Poppins, sans-serif' }}>
                                        {task.priority}
                                    </Typography>
                                </Box>
                                <Box sx={{ display: 'flex', flexDirection: 'column', alignItems: 'center', marginLeft: '10px' }}>
                                    <Typography variant="subtitle2" component="div" style={{ fontFamily: 'Poppins, sans-serif' }}>
                                        Category
                                    </Typography>

                                    <Typography variant="subtitle1" component="div">
                                        <Chip size="small" label={task.category} color="primary" variant="outlined" style={{ fontFamily: 'Poppins, sans-serif' }} />
                                    </Typography>
                                </Box>
                            </Box>
                        </CardContent>
                        <Box sx={{ display: 'flex', alignItems: 'center', justifyContent: 'flex-end', pl: 1, pb: 1 }}>
                            <IconButton aria-label="edit">
                                <EditIcon color='primary' />
                            </IconButton>

                            <ModalDelete taskId={task.id} />
                        </Box>
                    </Box>
                </Card>
            ))}
        </div>
    );
}
