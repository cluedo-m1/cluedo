# Image du front : compilation Angular, puis fichiers statiques servis par nginx.
FROM node:24-alpine AS construction
WORKDIR /app
COPY package.json package-lock.json ./
RUN npm ci --no-audit --no-fund
COPY . .
RUN npm run build

FROM nginx:1.29-alpine
COPY nginx.conf /etc/nginx/conf.d/default.conf
COPY --from=construction /app/dist/cluedo-front/browser /usr/share/nginx/html
EXPOSE 80
