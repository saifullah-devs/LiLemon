import express, { Request, Response } from 'express';
import dotenv from 'dotenv';
import authRoutes from './routes/authRoutes';
import menuRoutes from './routes/menuRoutes';

dotenv.config();

const app = express();
const port = process.env.PORT || 3000;

// Middleware
app.use(express.json());

// Routes
app.get('/', (req: Request, res: Response) => {
    res.send('Kotlin App API is running cleanly!');
});

// Mount the auth routes
app.use('/auth', authRoutes);
app.use('/api/menu', menuRoutes);

app.listen(port, () => {
    console.log(`Server is running on http://localhost:${port}`);
});