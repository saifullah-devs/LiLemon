import { Router } from 'express';
import { getCategories, getMenu, getDishDetails, getWeeklySpecials } from '../controllers/menuController';

const router = Router();

// GET /api/menu/categories
router.get('/categories', getCategories);

// GET /api/menu/weekly-specials (MUST BE ABOVE /:id)
router.get('/weekly-specials', getWeeklySpecials);

// GET /api/menu
router.get('/', getMenu);

// GET /api/menu/:id (MUST BE AT THE VERY BOTTOM)
router.get('/:id', getDishDetails);

export default router;