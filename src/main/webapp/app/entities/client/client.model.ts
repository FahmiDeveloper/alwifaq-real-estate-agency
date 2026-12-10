import dayjs from 'dayjs/esm';

export interface IClient {
  id: number;
  name?: string | null;
  phone?: string | null;
  email?: string | null;
  createdAt?: dayjs.Dayjs | null;
}

export type NewClient = Omit<IClient, 'id'> & { id: null };
