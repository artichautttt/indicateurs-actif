import { Injectable } from "@angular/core";
import { HttpClient } from '@angular/common/http';
import { Observable} from 'rxjs';
import {Indicateur } from '../models/indicateur';
import {Actif} from '../models/actif';

@Injectable({
  providedIn: 'root'
})

export class IndicateurService{
  private apiUrl : string = 'http://localhost:8080/api/indicateurs';
  constructor(private http : HttpClient) {}

  public getAll() : Observable<Indicateur[]> {
    return this.http.get<Indicateur[]>(this.apiUrl)
  }

  public getById(id : number) : Observable<Indicateur>{
    return this.http.get<Indicateur>(`${this.apiUrl}/${id}`)
  }

  public create(indicateur : Indicateur) : Observable<Indicateur>{
    return this.http.post<Indicateur>(this.apiUrl, indicateur)
  }

  public delete( id : number ): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`)
  }
}
