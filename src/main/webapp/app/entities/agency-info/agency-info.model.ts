export interface IAgencyInfo {
  id: number;
  name?: string | null;
  logoUrl?: string | null;
  headerPhotoUrl?: string | null;
  phone?: string | null;
  whatsappNumber?: string | null;
  address?: string | null;
  openingHours?: string | null;
  aboutText?: string | null;
  latitude?: number | null;
  longitude?: number | null;
}

export type NewAgencyInfo = Omit<IAgencyInfo, 'id'> & { id: null };
