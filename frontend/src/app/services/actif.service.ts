import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable} from 'rxjs';
import { Actif } from '../models/actif';

@Injectable({
  providedIn: 'root'
})

export class ActifService {
  private apiUrl : string = 'http://localhost:8080/api/actifs';

  constructor(private http: HttpClient) {}

  public getAll() : Observable<Actif[]> {
    return this.http.get<Actif[]>(this.apiUrl)
  }

  public getById(id : number) : Observable<Actif>{
    return this.http.get<Actif>(`${this.apiUrl}/${id}`)
  }

  public create(actif : Actif) : Observable<Actif>{
    return this.http.post<Actif>(this.apiUrl, actif)
  }

  public delete( id : number ): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`)
  }
}
