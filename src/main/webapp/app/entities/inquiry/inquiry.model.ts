import dayjs from 'dayjs/esm';
import { IClient } from 'app/entities/client/client.model';
import { IProperty } from 'app/entities/property/property.model';
import { IUser } from 'app/entities/user/user.model';
import { InquirySource } from 'app/entities/enumerations/inquiry-source.model';
import { InquiryStatus } from 'app/entities/enumerations/inquiry-status.model';

export interface IInquiry {
  id: number;
  message?: string | null;
  source?: keyof typeof InquirySource | null;
  status?: keyof typeof InquiryStatus | null;
  privateNote?: string | null;
  createdAt?: dayjs.Dayjs | null;
  client?: Pick<IClient, 'id' | 'name'> | null;
  property?: Pick<IProperty, 'id' | 'reference'> | null;
  enteredBy?: Pick<IUser, 'id' | 'login'> | null;
  processedBy?: Pick<IUser, 'id' | 'login'> | null;
}

export type NewInquiry = Omit<IInquiry, 'id'> & { id: null };
