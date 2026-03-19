echo 'START IOS TEST'
OS=ios npm run test &

sleep 3

echo 'START ANDROID TEST'
OS=android npm run test &