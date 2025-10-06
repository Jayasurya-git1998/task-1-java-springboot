import { platformBrowserDynamic } from '@angular/platform-browser-dynamic';
import { AppModule } from './app/app.module';

// Bootstraps (starts) your Angular app
platformBrowserDynamic()
  .bootstrapModule(AppModule)
  .catch(err => console.error(err));
