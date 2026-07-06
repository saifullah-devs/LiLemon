import { Request, Response } from 'express';
import { supabase } from '../config/supabase';

// --- REGISTER A NEW USER ---
export const register = async (req: Request, res: Response): Promise<void> => {
    // 1. Extract the name alongside email and password from the Android request
    const { name, email, password } = req.body;

    try {
        // 2. Create the secure user in Supabase Auth
        const { data: authData, error: authError } = await supabase.auth.signUp({
            email,
            password,
        });

        // If the email is taken or password is too weak, stop here and throw the error
        if (authError) throw authError;

        // 3. If Auth was successful, save their Name in our new 'users' table
        if (authData.user) {
            const { error: dbError } = await supabase
                .from('users')
                .insert([
                    {
                        id: authData.user.id, // Link this row exactly to their Auth account!
                        name: name,
                        email: email
                    }
                ]);

            // If saving to the database fails, throw that error
            if (dbError) throw dbError;
        }

        // 4. Send success back to the Android app!
        res.status(201).json({ message: "User registered successfully", user: authData.user });
        
    } catch (error: any) {
        console.error("Registration Error:", error.message);
        res.status(400).json({ error: error.message });
    }
};

// --- LOGIN AN EXISTING USER ---
export const login = async (req: Request, res: Response): Promise<void> => {
    // ... keep your existing login code exactly the same!
    const { email, password } = req.body;

    try {
        const { data, error } = await supabase.auth.signInWithPassword({
            email,
            password,
        });

        if (error) throw error;

        res.status(200).json({ message: "Login successful", session: data.session });
    } catch (error: any) {
        res.status(401).json({ error: error.message });
    }
};