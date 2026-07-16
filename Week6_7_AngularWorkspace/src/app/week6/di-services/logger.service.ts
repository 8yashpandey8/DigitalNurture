import { Injectable } from '@angular/core';

@Injectable({
  providedIn: 'root'
})
export class LoggerService {
  private logs: string[] = [];

  log(message: string) {
    const entry = `[${new Date().toLocaleTimeString()}] ${message}`;
    console.log(entry);
    this.logs.push(entry);
  }

  getLogs() {
    return this.logs;
  }
}
