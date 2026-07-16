import { Component, Input, Output, EventEmitter, OnInit, OnDestroy } from '@angular/core';

@Component({
  selector: 'app-child',
  standalone: true,
  template: `
    <div style="background-color: #f0f8ff; padding: 10px; border-radius: 5px;">
      <h4>Child Component</h4>
      <p>Message from parent: <strong>{{ childMessage }}</strong></p>
      <button (click)="sendUpdate()">Send Update to Parent</button>
    </div>
  `
})
export class ChildComponent implements OnInit, OnDestroy {
  @Input() childMessage: string = '';
  @Output() notifyParent = new EventEmitter<string>();

  ngOnInit() {
    console.log('ChildComponent: ngOnInit lifecycle hook called.');
  }

  ngOnDestroy() {
    console.log('ChildComponent: ngOnDestroy lifecycle hook called.');
  }

  sendUpdate() {
    this.notifyParent.emit('Button clicked in child at ' + new Date().toLocaleTimeString());
  }
}
