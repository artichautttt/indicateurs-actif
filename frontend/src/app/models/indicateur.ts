import { Actif } from './actif';

export interface Indicateur {
  id: number;
  nom: string;
  valeur: number;
  unite: string;
  dateMesure: string;
  actif: Actif;
}
