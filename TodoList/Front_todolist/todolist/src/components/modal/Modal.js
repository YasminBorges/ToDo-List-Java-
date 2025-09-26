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
import Select, { SelectChangeEvent } from '@mui/material/Select';

import { useState } from 'react';



export default function BasicModal() {
  const [open,setOpen] = useState(false);
  const [task, setTask] = useState({
    taskName: '',
    date: null,
    priority: '',
    category: ''
});

const handleChange = (event) => {
  const { name, value } = event.target;
  setTask(prevState => ({
      ...prevState,
      [name]: value
  }));
};

const handleDateChange = (date) => {
  setTask(prevState => ({
      ...prevState,
      date: date
  }));
};

const handleSubmit = () => {
  axios.post('http://localhost:8080/api/task', task)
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
      <Fab style={{ background: '#032859', color: 'white' }} size="medium" aria-label="add" onClick={openDialog}>
        <AddIcon />
      </Fab>

      <Dialog open={open} fullWidth maxWidth='sm' PaperProps={{ sx: { borderRadius: '10px' } }}>
        <DialogTitle>Add Task</DialogTitle>
        <DialogContent>
          <form>
            <Box sx={{ display: 'flex', flexDirection: 'column', gap: '1rem', minWidth: '300px' }}>
              <Box sx={{ display: 'flex', gap: '1rem' }}>
                <TextField label="Task" variant="outlined" fullWidth name="description" value={task.description}
                  onChange={handleChange} />
                <LocalizationProvider dateAdapter={AdapterDayjs}>
                  <DatePicker label="Date"  value={task.date} onChange={handleDateChange} fullWidth />
                </LocalizationProvider>
              </Box>
              <Box sx={{ display: 'flex', gap: '1rem' }}>
                <FormControl fullWidth>
                  <InputLabel id="demo-select-label">Priority</InputLabel>
                  <Select
                    style={{ fontFamily: 'Poppins, sans-serif'}}
                    labelId="demo-select-label"
                    id="demo-select"
                    label="Priority"
                    name="priority"
                    value={task.priority}
                    onChange={handleChange}
                    fullWidth>
                    <MenuItem value="High">High</MenuItem>
                    <MenuItem value="Medium">Medium</MenuItem>
                    <MenuItem value="Low">Low</MenuItem>
                  </Select>
                </FormControl>
                <TextField label="Category" variant="outlined"  name="category" value={task.category}
                  onChange={handleChange} fullWidth />
              </Box>
            </Box>
          </form>
        </DialogContent>
        <DialogActions>
          <Button variant='contained' color="success" onClick={handleSubmit} style={{ fontFamily: 'Poppins, sans-serif'}}>Submit</Button>
          <Button variant='contained' color='error' onClick={closeDialog} style={{ fontFamily: 'Poppins, sans-serif'}}>Cancel</Button>
        </DialogActions>
      </Dialog>
    </div>
  );
}