import * as React from 'react';
import Fab from '@mui/material/Fab';
import AddIcon from '@mui/icons-material/Add';
import InputLabel from '@mui/material/InputLabel';
import MenuItem from '@mui/material/MenuItem';
import FormControl from '@mui/material/FormControl';
import '@fontsource/poppins/400.css';
import Modal from '../modal/Modal';
import Select, { SelectChangeEvent } from '@mui/material/Select';



export default function Header(){
    return(
      <div style={{display:'flex',flexDirection: 'row', justifyContent: 'space-evenly', alignItems: 'center'}}>
        {/* <Fab style={{background:'#032859',color:"white"}} size="medium"  aria-label="add">
          <AddIcon />
        </Fab> */}
        <Modal/>

        <FormControl sx={{ m: 1, minWidth: 120 }} size="small">
          <InputLabel id="demo-select-small-label">Status</InputLabel>
          <Select style={{ fontFamily: 'Poppins, sans-serif'}}
            labelId="demo-select-small-label"
            id="demo-select-small"
            label="Status"
          >
            <MenuItem value={0}>All</MenuItem>
            <MenuItem value={20}>Incomplete</MenuItem>
            <MenuItem value={30}>Completed</MenuItem>
          </Select>
        </FormControl>

        
      </div>
      
    );
}