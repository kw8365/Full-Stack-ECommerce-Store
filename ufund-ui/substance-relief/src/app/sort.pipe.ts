import { Pipe, PipeTransform } from '@angular/core';

@Pipe({
  name: 'sort',
  pure: false // Add this for dynamic sorting (but impacts performance)
})
export class SortPipe implements PipeTransform {
  transform(items: any[], field: string, order: 'asc'|'desc' = 'asc'): any[] {
    if (!items || !Array.isArray(items)) return items;
    
    // Create new array to avoid mutating original
    return [...items].sort((a, b) => {
      // Handle nested properties (e.g., 'user.name')
      const aValue = field.split('.').reduce((o, i) => o?.[i], a);
      const bValue = field.split('.').reduce((o, i) => o?.[i], b);

      // Handle null/undefined values
      if (aValue == null) return order === 'asc' ? 1 : -1;
      if (bValue == null) return order === 'asc' ? -1 : 1;

      // Numeric comparison
      if (!isNaN(aValue) && !isNaN(bValue)) {
        return order === 'asc' ? aValue - bValue : bValue - aValue;
      }

      // String comparison
      return order === 'asc' 
        ? String(aValue).localeCompare(String(bValue))
        : String(bValue).localeCompare(String(aValue));
    });
  }
}