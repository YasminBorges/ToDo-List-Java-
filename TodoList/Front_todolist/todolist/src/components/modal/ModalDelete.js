import * as React from 'react';
import Button from '@mui/material/Button';
import TextField from '@mui/material/TextField';
import Dialog from '@mui/material/Dialog';
import DialogActions from '@mui/material/DialogActions';
import DialogContent from '@mui/material/DialogContent';
import { LocalizationProvider } from '@mui/x-date-pickers/LocalizationProvider';
import '@fontsource/poppins/400.css';
import { DatePicker } from '@mui/x-date-pickers/DatePicker';
import { AdapterDayjs } from '@mui/x-date-pickers/AdapterDayjs';
import Box from '@mui/material/Box';
import Fab from '@mui/material/Fab';
import AddIcon from '@mui/icons-material/Add';
import DialogTitle from '@mui/material/DialogTitle';
import InputLabel from '@mui/material/InputLabel';
import MenuItem from '@mui/material/MenuItem';
import FormControl from '@mui/material/FormControl';
import axios from 'axios';
import '@fontsource/poppins/400.css';
import IconButton from '@mui/material/IconButton';
import DeleteIcon from '@mui/icons-material/Delete';
import Select, { SelectChangeEvent } from '@mui/material/Select';

import { useState } from 'react';
import { DialogContentText } from '@mui/material';



export default function ModalDelete({ taskId }) {
    const [open, setOpen] = useState(false);

    const handleSubmit = () => {
        axios.delete(`http://localhost:8080/api/task/${taskId}`)
            .then(response => {
                console.log('Task created successfully:', response.data);
                closeDialog();
            })
            .catch(error => {
                console.error('Error creating task:', error);
            });
    };

    const openDialog = () => {
        setOpen(true);
    };

    const closeDialog = () => {
        setOpen(false);
    };
    return (

        <div>
           
            <IconButton aria-label="delete" onClick={openDialog}>
                <DeleteIcon color="error" />
            </IconButton>

            <Dialog open={open} fullWidth maxWidth='sm' PaperProps={{ sx: { borderRadius: '10px' } }}>
                <DialogTitle>Add Task</DialogTitle>
                <DialogContent>
                    <DialogContentText>Tem certeza que deseja apagar?</DialogContentText>
                </DialogContent>
                <DialogActions>
                    <Button variant='contained' color="success" onClick={handleSubmit} style={{ fontFamily: 'Poppins, sans-serif' }}>Submit</Button>
                    <Button variant='contained' color='error' onClick={closeDialog} style={{ fontFamily: 'Poppins, sans-serif' }}>Cancel</Button>
                </DialogActions>
            </Dialog>
        </div>
    );
}