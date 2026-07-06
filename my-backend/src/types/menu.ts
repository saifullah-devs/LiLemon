export interface Category {
    id: string;
    name: string;
    description?: string;
}

export interface Product {
    id: string;
    name: string;
    description?: string;
    price: number;
    category_id?: string;
    image_url?: string;
    delivery_time?: number;
    is_addon_only: boolean;
    category?: { name: string }; // Joined from categories table
    addons?: Product[]; // Joined from product_addons table
}

export interface WeeklySpecial {
    id: string;
    product_id: string;
    promotional_text?: string;
    is_active: boolean;
    product?: Product; // Joins the full product details automatically
}