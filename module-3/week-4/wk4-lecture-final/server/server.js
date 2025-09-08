import {catsList} from './data.js';
import express from 'express';
import cors from 'cors';

const app = express();
app.use(cors());

const port = 3000;

app.get('/cats', (req, res) => {
    res.send(catsList);
});

app.listen(port, () => {
    console.log(`Server listening on port ${port}`);
});
