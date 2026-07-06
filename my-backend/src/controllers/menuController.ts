import { Request, Response } from 'express';
import { supabase } from '../config/supabase'; // Adjust path to where your Supabase client is initialized

// 1. Fetch all categories
export const getCategories = async (req: Request, res: Response) => {
    try {
        const { data, error } = await supabase
            .from('categories')
            .select('*');

        if (error) throw error;
        
        res.status(200).json({ categories: data });
    } catch (error: any) {
        res.status(500).json({ error: error.message });
    }
};

// 2. Fetch the main menu (hides products that are strictly add-ons)
export const getMenu = async (req: Request, res: Response) => {
    try {
        const { data, error } = await supabase
            .from('products')
            .select('*, category:categories(name)') // Joins the category name automatically!
            .eq('is_addon_only', false); // Only get main dishes

        if (error) throw error;
        
        res.status(200).json({ menu: data });
    } catch (error: any) {
        res.status(500).json({ error: error.message });
    }
};

// 3. Fetch a specific dish AND its associated add-ons
export const getDishDetails = async (req: Request, res: Response) => {
    const { id } = req.params;

    try {
        // A. Get the main dish details
        const { data: dish, error: dishError } = await supabase
            .from('products')
            .select('*, category:categories(name)')
            .eq('id', id)
            .single();

        if (dishError) throw dishError;
        if (!dish) {
            return res.status(404).json({ error: 'Dish not found' });
        }

        // B. Get the linked add-ons through the junction table
        const { data: addonsData, error: addonsError } = await supabase
            .from('product_addons')
            .select('addon:products!addon_id(*)') // Magically fetches the full product profile of the add-on
            .eq('product_id', id);

        if (addonsError) throw addonsError;

        // C. Clean up the nested response into a flat array of addon products
        const addons = addonsData?.map(item => item.addon) || [];

        // D. Combine them into one neat package for the Android app
        const fullDishDetails = {
            ...dish,
            addons: addons
        };

        res.status(200).json({ dish: fullDishDetails });
    } catch (error: any) {
        res.status(500).json({ error: error.message });
    }
};

// 4. Fetch Active Weekly Specials
export const getWeeklySpecials = async (req: Request, res: Response) => {
    try {
        const { data, error } = await supabase
            .from('weekly_specials')
            .select(`
                id, 
                promotional_text, 
                product:products(*, category:categories(name))
            `)
            .eq('is_active', true);

        if (error) throw error;
        
        // Clean up the response so it's easy for the Android app to read
        // This maps the array so the product data is at the top level, 
        // alongside the promotional text
        const formattedSpecials = data.map((special: any) => ({
            special_id: special.id,
            promotional_text: special.promotional_text,
            ...special.product // Spreads the product details (name, price, image)
        }));

        res.status(200).json({ weekly_specials: formattedSpecials });
    } catch (error: any) {
        res.status(500).json({ error: error.message });
    }
};