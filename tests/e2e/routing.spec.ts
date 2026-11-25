import { test, expect } from '@playwright/test';

test.describe('Routing and Device Redirection', () => {
  test('explicit ?mode=desktop loads Report Studio Desktop', async ({ page }) => {
    await page.goto('/?mode=desktop', { waitUntil: 'domcontentloaded' });
    await expect(page).toHaveURL(/.*report_studio_desktop\.html/);
    await expect(page).toHaveTitle(/Report Studio.*Desktop/);
  });

  test('explicit ?mode=mobile loads Report Studio Mobile', async ({ page }) => {
    await page.goto('/?mode=mobile', { waitUntil: 'domcontentloaded' });
    await expect(page).toHaveURL(/.*report_studio_mobile\.html/);
    await expect(page).toHaveTitle(/Report Studio.*Mobile/);
  });

  test('direct URL access for desktop workstation works cleanly', async ({ page }) => {
    await page.goto('/report_studio_desktop.html', { waitUntil: 'domcontentloaded' });
    await expect(page).toHaveTitle(/Report Studio.*Desktop/);
    const skipBtn = page.locator('#skip-splash-btn');
    if (await skipBtn.isVisible({ timeout: 2000 }).catch(() => false)) {
      await skipBtn.click();
    }
    await expect(page.locator('#app')).toBeVisible();
  });

  test('direct URL access for mobile studio works cleanly', async ({ page }) => {
    await page.goto('/report_studio_mobile.html', { waitUntil: 'domcontentloaded' });
    await expect(page).toHaveTitle(/Report Studio.*Mobile/);
    const skipBtn = page.locator('#skip-splash-btn');
    if (await skipBtn.isVisible({ timeout: 2000 }).catch(() => false)) {
      await skipBtn.click();
    }
    await expect(page.locator('#app')).toBeVisible();
  });
});
