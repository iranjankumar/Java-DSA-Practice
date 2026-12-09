public class Array024 {
    public static int Trapping_Rainwater(int height[]){ // O(n) - timeComplectity
        int n = height.length;
        //lefMax Boundary - array
        int leftMax[] = new int[n];
        leftMax[0] = height[0];
        for(int i = 1;i<n;i++){
            leftMax[i] = Math.max(height[i], leftMax[i-1]);
        }

        //RightMax Boundary - array
        int RightMax[] = new int[n];
        RightMax[n-1] = height[n-1];
        for(int i =n-2;i>=0;i--){
            RightMax[i] = Math.max(height[i], RightMax[i+1]);
        }
        //loop
        int trappedWater = 0;
        for(int i = 0;i<n;i++){
            //WaterLevel = min(LeftMax Boundary, RightMax Boundary)

            int WaterLevel = Math.min(leftMax[i], RightMax[i]);
            // Trapped water = waterLevel - width/Height[i]

            trappedWater += WaterLevel - height[i];
        }
        return trappedWater;
        
    }
    public static void main(String[] args) {
        int height[] = {4, 2, 0, 6, 3, 2, 5};
        System.out.println(Trapping_Rainwater(height));

    }
}
